package com.example.Online_Shoe_Store.controller;



import com.example.Online_Shoe_Store.model.HomePage;
import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.repository.HomeRepo;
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
public class HomeController {

    @Autowired
    private HomeRepo homeRepo;

    @Autowired
    private UserRepo userRepo;


    @GetMapping({"/home"})
    public String homePage(Model model, Principal principal) {
        model.addAttribute("trendingProducts", homeRepo.findAll());

        UserPage loggedInUser = userRepo.findByUsername(principal.getName()).get();
        model.addAttribute("userRole", loggedInUser.getRole());

        return "indexPage";
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/trend/add")
    public String trendingProductForm(Model model) {
        model.addAttribute("homePage", new HomePage());
        return "index_form";
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/trend/add")
    public String trendsProductImage(@ModelAttribute("trendingProduct") HomePage homePage,
                                @RequestParam("image") MultipartFile trendFile) throws IOException {

        if (!trendFile.isEmpty()) {
            String fileName = trendFile.getOriginalFilename();
            String uploadDir = System.getProperty("user.dir") + "/trends-images/";

            File folder = new File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            Path path = Paths.get(uploadDir + fileName);
            Files.write(path, trendFile.getBytes());
            homePage.setTrend_image(fileName);
        }

        homeRepo.save(homePage);
        return "redirect:/home";
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/home/delete/{id}")
    public String deleteTrend(@PathVariable Long id) {
        homeRepo.deleteById(id);
        return "redirect:/home";
    }

}
