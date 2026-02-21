package ru.itis.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ru.itis.demo.models.User;
import ru.itis.demo.services.RoleService;
import ru.itis.demo.services.UserService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AdminController {
    private final RoleService roleService;
    private final UserService userService;

    public AdminController(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;

    }

    @GetMapping("/admin")
    public String getAdminPage() {
        return "others/admin_page";
    }

    @PostMapping("/createRole")
    public String postCreationRoles(@RequestParam String role) {
       //System.out.println(Objects.requireNonNullElse(role, "Role is null"));
        roleService.createRole(role);
        return "redirect:/success";
    }


    @PostMapping("createUser")
    public String postCreationUsers(@RequestBody User user) {
        userService.saveUser(user);
        return "redirect:/success";
    }


    @PostMapping("/updateUserRole")
    public String putUpdateUser(@RequestParam String role, @RequestParam String username) {
        roleService.addRoleToUser(username, role);
        return "redirect:/success";
    }


    @PostMapping("/updateUserStatus")
    public String putUpdateUserStatus(@RequestParam String username, @RequestParam boolean status) {
        userService.findUserByUsername(username).ifPresent(user -> {
            user.setVerified(status);
            userService.saveUser(user);
        });
        return "redirect:/success";
    }

    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam String username) {
        userService.findUserByUsername(username).ifPresent(user -> {
            user.setVerified(false);
        });
        return "redirect:/success";
    }

    @GetMapping("/getUsers")
    public String getUsers() {
        List<String> allUsernames = userService.findUsernames();
        for (String username : allUsernames) {
            System.out.println(username);
        }

        return "redirect:/success";
    }






}
