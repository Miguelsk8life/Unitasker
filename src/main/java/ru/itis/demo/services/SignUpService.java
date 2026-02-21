package ru.itis.demo.services;

import org.springframework.stereotype.Service;
import ru.itis.demo.dto.UserForm;

@Service
public interface SignUpService {
    void sendEmailWithConfirmationCode(String email);
    boolean saveUser(UserForm userForm);
    String generateConfirmationCode();
    boolean verifyConfirmationCode(String confirmationCode, String code);
}
