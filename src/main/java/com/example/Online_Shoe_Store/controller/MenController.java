package com.example.Online_Shoe_Store.controller;


import com.example.Online_Shoe_Store.model.MenPage;
import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.repository.MenRepo;
import com.example.Online_Shoe_Store.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
@Controller
public class MenController {

    @Autowired
    private MenRepo menRepo;


    @Autowired
    private UserRepo userRepo;

    @GetMapping("/shop/men")
    public String listMensProducts(Model model, Principal principal) {
        model.addAttribute("menProducts", menRepo.findAll());

        UserPage loggedInUser = userRepo.findByUsername(principal.getName()).get();
        model.addAttribute("userRole", loggedInUser.getRole());

        return "menPage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/men/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("menPage", new MenPage());
        return "men_form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/men/add")
    public String addMenImage(@ModelAttribute("menProduct") MenPage menPage,
                             @RequestParam("image") MultipartFile imageFile) throws IOException {
        if (!imageFile.isEmpty()) {
            String fileName = imageFile.getOriginalFilename();
            String uploadDir = System.getProperty("user.dir") + "/mens-images/";

            File folder = new File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            Path path = Paths.get(uploadDir + fileName);
            Files.write(path, imageFile.getBytes());

            menPage.setMen_image(fileName);
        }

        menRepo.save(menPage);
        return "redirect:/shop/men";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/men/delete/{id}")
    public String deleteMenProduct(@PathVariable Long id) {
        menRepo.deleteById(id);
        return "redirect:/shop/men";
    }
}