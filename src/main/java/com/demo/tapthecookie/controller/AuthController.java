package com.demo.tapthecookie.controller;

import com.demo.tapthecookie.model.User;
import com.demo.tapthecookie.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {
        if (!userService.register(username, password)) {
            model.addAttribute("error", "Benutzername bereits vergeben oder ungueltig.");
            return "register";
        }
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        Optional<User> user = userService.login(username, password);
        if (user.isEmpty()) {
            model.addAttribute("error", "Falscher Benutzername oder Passwort.");
            return "login";
        }
        session.setAttribute("userId", user.get().getId());
        session.setAttribute("username", user.get().getUsername());
        return "redirect:/game";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
