package com.example.Online_Shoe_Store.controller;

import com.example.Online_Shoe_Store.model.KidPage;
import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.repository.KidRepo;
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
public class KidController {
    @Autowired
    private KidRepo kidRepo;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/shop/kid")
    public String listKidsProducts(Model model, Principal principal) {
        model.addAttribute("kidProducts", kidRepo.findAll());

        UserPage loggedInUser = userRepo.findByUsername(principal.getName()).get();
        model.addAttribute("userRole", loggedInUser.getRole());

        return "kidPage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/kid/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("kidPage", new KidPage());
        return "kid_form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/kid/add")
    public String addKidImage(@ModelAttribute("kidProduct") KidPage kidPage,
                              @RequestParam("image") MultipartFile imageFile) throws IOException {
        if (!imageFile.isEmpty()) {
            String fileName = imageFile.getOriginalFilename();
            String uploadDir = System.getProperty("user.dir") + "/kids-images/";

            File folder = new File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            Path path = Paths.get(uploadDir + fileName);
            Files.write(path, imageFile.getBytes());

            kidPage.setKid_image(fileName);
        }

        kidRepo.save(kidPage);
        return "redirect:/shop/kid";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/kid/delete/{id}")
    public String deleteKidProduct(@PathVariable Long id) {
        kidRepo.deleteById(id);
        return "redirect:/shop/men";
    }
}
