package ru.itis.demo.exceptions;

import org.springframework.http.HttpStatus;

public class EmailAndUsernameAlreadyExists extends CustomException{
    public EmailAndUsernameAlreadyExists(String email, String username) {
        super("This username : " + username + " and " + "email : " + email
                + " already exists", HttpStatus.CONFLICT);
    }
}
