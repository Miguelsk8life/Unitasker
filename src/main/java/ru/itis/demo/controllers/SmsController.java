package ru.itis.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.demo.services.SmsService;

@Controller
public class SmsController {
    @Autowired
    private SmsService smsService;

    @GetMapping("/sendSms")
    public String redirectToThisPage() {
        return "send_sms_page";
    }

    @PostMapping("/sendSms")
    public void sendSms(@RequestParam String phoneNumber, @RequestParam String message) {
        smsService.sendSms(phoneNumber, message);
    }
}
