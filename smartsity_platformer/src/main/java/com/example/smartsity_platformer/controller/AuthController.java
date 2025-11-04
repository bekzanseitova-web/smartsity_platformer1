package com.example.smartsity_platformer.controller;

import com.example.smartsity_platformer.model.User;
import com.example.smartsity_platformer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;


@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String role,
                           HttpSession session) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        userService.registerUser(user);

        session.setAttribute("user", user); // сессияға сақтаймыз

        if (role.equals("CITIZEN")) {
            return "redirect:/issues";
        } else {
            return "redirect:/citizens";
        }
    }


    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {
        User user = userService.login(username, password);
        if (user != null) {
            model.addAttribute("username", user.getUsername());
            return "welcome"; // кіру сәтті болса
        } else {
            model.addAttribute("error", "Қате логин немесе құпия сөз!");
            return "login";
        }
    }
}

