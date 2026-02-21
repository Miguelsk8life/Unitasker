package ru.itis.demo.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class ThemeController {
    @PostMapping("/set-color")
    public ResponseEntity<String> setTheme(@RequestParam String color, Principal principal, HttpServletResponse response) {

        String username = principal.getName();
        String cookieName = username + "_theme";

        // Crear la cookie
        Cookie colorCookie = new Cookie(cookieName, color);
        colorCookie.setPath("/"); // Accesible en toda la aplicación
        colorCookie.setMaxAge(30 * 24 * 60 * 60); // Expira en 30 días (en segundos)
        colorCookie.setHttpOnly(true); // Seguridad contra XSS
        colorCookie.setSecure(true); // Solo en HTTPS si estás en producción

        // Agregar la cookie a la respuesta
        response.addCookie(colorCookie);

        return ResponseEntity.ok("Theme preference saved");
    }

    static String getThemePage(HttpServletRequest req ,  Principal principal) {
        String color = "dark";
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(principal.getName() + "_theme")) {
                    color = cookie.getValue();
                }
            }
        }
        return color;
    }
}
