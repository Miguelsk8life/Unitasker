package ru.itis.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String signIn() {
        return "others/login_page";
    }

   /* @GetMapping("/perform_logout")
    public String logout() {
        return "others/login_page";
    }*/
}
