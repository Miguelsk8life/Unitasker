package ru.itis.demo.services;

import org.springframework.stereotype.Service;
import ru.itis.demo.models.Chat;
import ru.itis.demo.repositories.ChatRepository;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {
    private final ChatRepository chatRepository;
    private final Map<String, String> confirmationCodes = new ConcurrentHashMap<>();

    public ChatService(ChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }
    public void saveChat(Chat chat) {
        chatRepository.save(chat);
    }
    public String getCodeAssignedToAUsername(String username) {
        String confirmationCode = generationConfirmationCode();
        confirmationCodes.put(username, confirmationCode);
        return confirmationCode;
    }

    public boolean verifyConfirmationCode(String username, String confirmationCode){
        String storedConfirmationCode = confirmationCodes.get(username);
        if(storedConfirmationCode.equals(confirmationCode)){
            confirmationCodes.remove(username);
            return true;
        }
        return false;
    }

    public String generationConfirmationCode(){
        return String.format("%06d", new Random().nextInt(999999));
    }

    public Chat findByUserId(Long userId) {
        return chatRepository.findByUserId(userId);
    }
}
