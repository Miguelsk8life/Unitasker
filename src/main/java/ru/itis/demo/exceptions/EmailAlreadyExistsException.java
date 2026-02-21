package ru.itis.demo.exceptions;

import org.springframework.http.HttpStatus;

public class EmailAlreadyExistsException extends CustomException {
    public EmailAlreadyExistsException(String email) {
        super("This email " + email + "was already registered", HttpStatus.CONFLICT);
    }
}
