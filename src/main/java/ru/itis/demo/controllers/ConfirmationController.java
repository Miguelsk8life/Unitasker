package ru.itis.demo.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.demo.services.SignUpService;

@Controller
public class ConfirmationController {

    private final SignUpService signUpService;

    public ConfirmationController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    @GetMapping("/confirm")
    public String getConfirmationPage() {
        return "others/confirmation_code_page";
    }

    @PostMapping("/confirm")
    public String confirmationPost(@RequestParam("email") String email , @RequestParam("code") String code) {
     if(signUpService.verifyConfirmationCode(email , code)) {
         return "redirect:/login";
     }
     else {
         return "redirect:/error";
     }
    }
}
