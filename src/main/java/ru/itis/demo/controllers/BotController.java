package ru.itis.demo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import ru.itis.demo.services.ChatService;
import ru.itis.demo.services.TelegramApiService;
import ru.itis.demo.services.UserService;

import java.io.IOException;
import java.security.Principal;

    @Controller
    public class BotController {
        private final TelegramApiService telegramApiService;
        private final ChatService chatService;

        public BotController(TelegramApiService telegramApiService, ChatService chatService) {
            this.telegramApiService = telegramApiService;
            this.chatService = chatService;
        }


        @GetMapping("/getTelegramMessagePage")
        public String sendTelegramMessage(){
            return "telegram/send_telegramMessage_page";
        }


        @PostMapping("/sendTelegramMessage")
        public void postParametersAndSendMessage(@RequestParam String chatId, @RequestParam String message) {
            //chatId = chat_id5529304955;
            //userId = user_id5529304955
            System.out.println("chatId: " + chatId);
            System.out.println("message: " + message);

            try{
             telegramApiService.sendMessage(chatId, message);

            }
            catch(IOException e){
                System.out.println("error : " + e.getMessage());
            }
        }


        @GetMapping("/startBot")
        public String startTelegramBot(Principal principal, Model model , HttpServletRequest request) {
            String themePage = ThemeController.getThemePage(request , principal);
           String confirmationCode = chatService.getCodeAssignedToAUsername(principal.getName());
           model.addAttribute("themePage", themePage);
            model.addAttribute("confirmationCode" , confirmationCode);
            return "others/start_bot_page";
        }
    }
