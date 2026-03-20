package com.example.miniecommerce.controller;

import com.example.miniecommerce.model.User;
import com.example.miniecommerce.service.UserService;
import com.example.miniecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.security.Principal;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        if (principal != null) {
            User user = userService.findByEmail(principal.getName());
            if (user != null) {
                model.addAttribute("username", user.getName());
            }
        }
        return "home";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/products")
    public String products() {
        return "products";
    }

    @GetMapping("/product-list")
    public String productList(Model model, Principal principal) {
        if (principal != null) {
            User user = userService.findByEmail(principal.getName());
            if (user != null) {
                model.addAttribute("username", user.getName());
            }
        }
        model.addAttribute("products", productService.getAllProducts());
        return "product-list";
    }

    @GetMapping("/product-details")
    public String details() {
        return "product-details";
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

    @GetMapping("/order-success")
    public String success() {
        return "order-success";
    }
}
