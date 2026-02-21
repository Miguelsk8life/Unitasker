package ru.itis.demo.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.itis.demo.dto.UserForm;
import ru.itis.demo.services.SignUpService;

@Controller
public class SignUpController {


    private final SignUpService signUpService;

    public SignUpController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    @GetMapping("/signUp")
    public String signUp(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "others/sign_up_page";
    }

    @PostMapping("/signUp")
    public String signUp(@ModelAttribute("userForm") UserForm userForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "others/sign_up_page";
        }
        if (signUpService.saveUser(userForm)) {
            return "redirect:/static/html/emailMessageSent.html";
        } else {
            model.addAttribute("errorMessage", "Error al registrar el usuario. Por favor, inténtelo de nuevo.");
            return "others/sign_up_page";
        }
    }
}

