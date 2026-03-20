package com.example.miniecommerce.controller;

import com.example.miniecommerce.model.User;
import com.example.miniecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid email or password.");
        }
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully.");
        }
        model.addAttribute("user", new User());
        return "index";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "index";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user,
            @RequestParam("confirmPassword") String confirmPassword, Model model) {
        try {
            if (!user.getPassword().equals(confirmPassword)) {
                throw new Exception("Passwords do not match!");
            }
            userService.registerUser(user);
            return "redirect:/login?success=true";
        } catch (Exception e) {
            model.addAttribute("regError", e.getMessage());
            return "index";
        }
    }
}
