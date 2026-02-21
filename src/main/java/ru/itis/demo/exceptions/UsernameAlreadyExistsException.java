package ru.itis.demo.exceptions;

import org.springframework.http.HttpStatus;

public class UsernameAlreadyExistsException extends CustomException{
    public UsernameAlreadyExistsException(String username){
        super("This username : " + username + "already exists"  , HttpStatus.CONFLICT);
    }
}
