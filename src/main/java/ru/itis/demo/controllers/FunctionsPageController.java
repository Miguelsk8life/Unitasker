package ru.itis.demo.controllers;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.security.Principal;

@Controller
public class FunctionsPageController {

    @GetMapping("/functions")
    public String getFunctionsPage(Model model, HttpServletRequest request,
                                   Principal principal) {
       String theme = ThemeController.getThemePage(request , principal);
       model.addAttribute("username", principal.getName());
       model.addAttribute("theme", theme);
        return "others/main_page";
    }
}