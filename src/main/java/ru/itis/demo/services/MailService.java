package ru.itis.demo.services;

import org.springframework.stereotype.Service;

@Service
public interface MailService {
    void sendEmailForConfirm(String email, String code);
}