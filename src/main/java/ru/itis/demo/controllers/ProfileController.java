package ru.itis.demo.controllers;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.demo.dto.UserDto;
import ru.itis.demo.models.User;
import ru.itis.demo.services.UserService;

import java.security.Principal;
import java.util.Objects;

@Controller
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("")
    public String editUserData(Principal principal, @RequestParam("new_username") String newUsername
            , @RequestParam("new_email") String newEmail, @RequestParam("new_password") String newPassword
    ) {
            User actualUser = userService.findUserByUsername(principal.getName()).orElse(null);
            User newUser = new User();
            if(newUsername != null) {
                newUser.setUsername(newUsername);
            }
            else{
                newUser.setUsername(Objects.requireNonNull(actualUser).getUsername());
            }
            if(newEmail != null) {
                newUser.setEmail(newEmail);
            }
            else{
                    newUser.setEmail(Objects.requireNonNull(actualUser).getEmail());
            }
            if(newPassword != null) {
                newUser.setPassword(newPassword);
            }
            else{
                newUser.setPassword(Objects.requireNonNull(actualUser).getPassword());
            }

        return null;
    }


    @GetMapping("/profile")
    public String showProfile(Principal principal , Model model , HttpServletRequest request){
        String color = ThemeController.getThemePage(request , principal );
        User user = userService.findUserByUsername(principal.getName()).orElse(null);
        UserDto userDto = UserDto.builder()
                .username(user != null ? user.getUsername() : "")
                .email(user != null ? user.getEmail() : "")
                .build();
        return "profile/profile_page";
    }
}
