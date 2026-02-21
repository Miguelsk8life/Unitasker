package ru.itis.demo.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.itis.demo.dto.TelegramUpdate;
import ru.itis.demo.models.Chat;
import ru.itis.demo.models.User;

import java.io.IOException;
import java.security.Principal;
import java.text.ParseException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class TelegramResponseHandler {
    private final TelegramApiService apiService;
    private final Set<Long> processedMessageIds = new HashSet<>();
    private final ChatService chatService;
    private final UserService userService;
    private final Map<String, User> pendingRegistrations = new ConcurrentHashMap<>();


    public TelegramResponseHandler(TelegramApiService apiService , ChatService chatService, UserService userService){
        this.apiService = apiService;
        this.chatService = chatService;
        this.userService = userService;
    }

    public void HandleUpdate(TelegramUpdate update) throws IOException {
        if (update.getMessage() != null && update.getMessage().getText() != null) {
            long messageId = update.getMessage().getMessageId();
            if (processedMessageIds.contains(messageId)) {
                return;
            }
            processedMessageIds.add(messageId);

            String chatId = String.valueOf(update.getMessage().getChat().getId());
            String text = update.getMessage().getText();

            try {
                if(text.equals("/start")) {
                    apiService.sendMessage(chatId,
                            "Please register your account with:\n" +
                                    "/Username your_username\n" +
                                    "/Code your_confirmation_code");
                }
                else if(text.startsWith("/Username ")) {
                    handleUsernameCommand(chatId, text.substring(10).trim());
                }
                else if(text.startsWith("/Code ")) {
                    handleCodeCommand(chatId, text.substring(6).trim());
                }
            } catch (Exception e) {
                log.error("Error processing message", e);
                apiService.sendMessage(chatId, "An error occurred. Please try again.");
            }

            log.info("Processing message - Chat ID: {}, Text: {}", chatId, text);
        }
    }

    private void handleUsernameCommand(String chatId, String username) throws IOException {
        if(username.isEmpty()) {
            apiService.sendMessage(chatId, "Username cannot be empty. Usage: /Username your_username");
            return;
        }

        userService.findUserByUsername(username)
                .ifPresentOrElse(
                        user -> {
                            pendingRegistrations.put(chatId, user);
                            try {
                                apiService.sendMessage(chatId, "Username accepted. Now please send your confirmation code with: /Code your_code");
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        },
                        () -> {
                            try {
                                apiService.sendMessage(chatId, "Username not found. Please check and try again.");
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                );
    }

    private void handleCodeCommand(String chatId, String code) throws IOException {
        if(code.isEmpty()) {
            apiService.sendMessage(chatId, "Code cannot be empty. Usage: /Code your_code");
            return;
        }

        User user = pendingRegistrations.get(chatId);
        if(user == null) {
            apiService.sendMessage(chatId, "Please send your username first with: /Username your_username");
            return;
        }

        if(chatService.verifyConfirmationCode(user.getUsername(), code)) {
            Chat chat = Chat.builder()
                    .user(user)
                    .chatId(Long.parseLong(chatId))
                    .build();

            chatService.saveChat(chat);
            pendingRegistrations.remove(chatId);
            apiService.sendMessage(chatId, "✅ Successful linking! You will now receive notifications here.");
        } else {
            apiService.sendMessage(chatId, "Invalid confirmation code. Please try again.");
        }
    }
}
