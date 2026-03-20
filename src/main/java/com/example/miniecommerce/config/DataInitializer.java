package com.example.miniecommerce.config;

import com.example.miniecommerce.model.Product;
import com.example.miniecommerce.model.User;
import com.example.miniecommerce.repository.UserRepository;
import com.example.miniecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

        @Autowired
        private ProductService productService;

        @Autowired
        private UserRepository userRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Override
        public void run(String... args) throws Exception {
                // Initialize Admin Account
                if (!userRepository.existsByEmail("admin@sportzone.com")) {
                        User admin = new User();
                        admin.setName("Master Admin");
                        admin.setEmail("admin@sportzone.com");
                        admin.setPassword(passwordEncoder.encode("admin123"));
                        admin.setRole("ROLE_ADMIN");
                        userRepository.save(admin);
                }

                if (productService.getAllProducts().isEmpty()) {
                        // Football
                        productService.saveProduct(new Product(null, "Elite Football Cleats", "Football", 149.99,
                                        "Dominate the pitch with precision and speed.",
                                        "https://images.unsplash.com/photo-1511886929837-354d827aae26?auto=format&fit=crop&w=600&q=80", true, "9"));
                        productService.saveProduct(new Product(null, "Pro Match Football", "Football", 45.00,
                                        "Official size and weight professional match football.",
                                        "https://images.unsplash.com/photo-1614632537190-23e4146777db?auto=format&fit=crop&w=600&q=80", true, null));
                        productService.saveProduct(new Product(null, "Goalkeeper Gloves", "Football", 35.99,
                                        "Max grip latex gloves for superior shot stopping.",
                                        "https://images.unsplash.com/photo-1543326727-cf6c39e8f84c?auto=format&fit=crop&w=600&q=80", true, null));

                        // Cricket
                        productService.saveProduct(new Product(null, "English Willow Bat", "Cricket", 199.99,
                                        "Premium English Willow cricket bat with excellent ping.",
                                        "https://images.unsplash.com/photo-1560529870-101caee7c770?auto=format&fit=crop&w=600&q=80", true, null));
                        productService.saveProduct(new Product(null, "Cricket Leather Ball", "Cricket", 15.00,
                                        "Test match quality red leather cricket ball.",
                                        "https://images.unsplash.com/photo-1531415074968-036ba1b575da?auto=format&fit=crop&w=600&q=80", true, null));

                        // Basketball
                        productService.saveProduct(new Product(null, "Indoor Basketball", "Basketball", 45.50,
                                        "Official indoor composite leather basketball.",
                                        "https://images.unsplash.com/photo-1515523110800-9415d13b84a8?auto=format&fit=crop&w=600&q=80", true, null));
                        productService.saveProduct(new Product(null, "High-Top Court Shoes", "Basketball", 129.99,
                                        "Maximum ankle support for intense court games.",
                                        "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=600&q=80", true, "10"));

                        // Tennis
                        productService.saveProduct(new Product(null, "Carbon Fiber Racket", "Tennis", 210.00,
                                        "Lightweight carbon fiber tennis racket for power serving.",
                                        "https://images.unsplash.com/photo-1518683525141-86f3453b3f6f?auto=format&fit=crop&w=600&q=80", true, null));
                        productService.saveProduct(new Product(null, "Professional Tennis Balls", "Tennis", 9.99,
                                        "Can of 3 premium pressurized tennis balls.",
                                        "https://images.unsplash.com/photo-1622279457486-62dcc4a431d6?auto=format&fit=crop&w=600&q=80", true, null));
                }
        }
}
