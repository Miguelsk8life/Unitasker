package ru.itis.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.itis.demo.exceptions.CustomException;
import ru.itis.demo.exceptions.EmailAlreadyExistsException;
import ru.itis.demo.exceptions.UsernameAlreadyExistsException;
import ru.itis.demo.repositories.UserRepository;
import ru.itis.demo.services.UserService;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/check")
public class AvailabilityController {

    private final UserService userService;

    public AvailabilityController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/username")
    public ResponseEntity<Map<String, Boolean>> checkUsernameAvailability(
                @RequestParam String username) {
        if(userService.existsUserByUsername(username)) {
            throw new UsernameAlreadyExistsException(username);
        }
        return ResponseEntity.ok(Collections.singletonMap("available", true));
    }

    @GetMapping("/email")
    public ResponseEntity<Map<String, Boolean>> checkEmailAvailability(
            @RequestParam String email) {
       if(userService.existsUserByEmail(email)){
            throw new EmailAlreadyExistsException(email);
        }
        return ResponseEntity.ok(Collections.singletonMap("available", true));
    }
}