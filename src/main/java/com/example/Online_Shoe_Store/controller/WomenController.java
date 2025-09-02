package com.example.Online_Shoe_Store.controller;

import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.model.WomenPage;
import com.example.Online_Shoe_Store.repository.UserRepo;
import com.example.Online_Shoe_Store.repository.WomenRepo;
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
public class WomenController {

    @Autowired
    private WomenRepo womenRepo;


    @Autowired
    private UserRepo userRepo;

    @GetMapping("/shop/women")
    public String listWomen(Model model, Principal principal) {
        model.addAttribute("womenProducts", womenRepo.findAll());

        UserPage loggedInUser = userRepo.findByUsername(principal.getName()).get();
        model.addAttribute("userRole", loggedInUser.getRole());

        return "womenPage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/women/add")
    public String showAddWomenForm(Model model) {
        model.addAttribute("womenPage", new WomenPage());
        return "women_form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/women/add")
    public String addWomen(@ModelAttribute("womenProduct") WomenPage womenPage,
                           @RequestParam("image") MultipartFile imageFile) throws IOException {
        if (!imageFile.isEmpty()) {
            String fileName = imageFile.getOriginalFilename();
            String uploadDir = System.getProperty("user.dir") + "/womens-images/";

            File folder = new File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            Path path = Paths.get(uploadDir + fileName);
            Files.write(path, imageFile.getBytes());

            womenPage.setWomen_image(fileName);
        }

        womenRepo.save(womenPage);
        return "redirect:/shop/women";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/women/delete/{id}")
    public String deleteWomen(@PathVariable Long id) {
        womenRepo.deleteById(id);
        return "redirect:/shop/women";
    }
}
