package com.example.Online_Shoe_Store.controller;

import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;



    @GetMapping("/login")
    public String loginPage() {
        return "loginPage";
    }


    @GetMapping("/register/page")
    public String registerPage(Model model) {
        model.addAttribute("userPage", new UserPage()); // ✅ fixed
        return "registerPage";
    }

    @PostMapping("/register/page")
    public String registerUser(@ModelAttribute UserPage userPage) {
        userPage.setPassword(passwordEncoder.encode(userPage.getPassword()));
        userRepo.save(userPage); // ✅ fixed
        System.out.println("saving: " + userPage.getUsername());

        return "redirect:/login";
    }
}
