package com.example.Online_Shoe_Store.controller;

import com.example.Online_Shoe_Store.model.*;
import com.example.Online_Shoe_Store.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private HomeRepo homeRepo;

    @Autowired
    private MenRepo menRepo;

    @Autowired
    private WomenRepo womenRepo;

    @Autowired
    private KidRepo kidRepo;


    @GetMapping("/trend_add_to_cart/{id}")
    public String addToCartTrend(@PathVariable Long id) {
        HomePage homePage = homeRepo.findById(id).orElse(null);
        if (homePage != null) {
            CartPage existing = cartRepo.findByCartIdAndCartCategory(id, "trend");
            if (existing != null) {
                existing.setCart_quantity(existing.getCart_quantity() + 1);
                existing.setCart_amount(existing.getCart_quantity() * homePage.getTrend_price());
                cartRepo.save(existing);
            } else {
                CartPage cartPage = new CartPage();
                cartPage.setCartId(id);
                cartPage.setCartCategory("trend");   // ✅ important
                cartPage.setCart_name(homePage.getTrend_name());
                cartPage.setCart_image(homePage.getTrend_image());
                cartPage.setCart_quantity(1);
                cartPage.setCart_amount(homePage.getTrend_price());
                cartRepo.save(cartPage);
            }
        }
        return "redirect:/home";
    }

    @GetMapping("/men_add_to_cart/{id}")
    public String addToCartMen(@PathVariable Long id) {
        MenPage menPage = menRepo.findById(id).orElse(null);
        if (menPage != null) {
            CartPage existing = cartRepo.findByCartIdAndCartCategory(id, "men");
            if (existing != null) {
                existing.setCart_quantity(existing.getCart_quantity() + 1);
                existing.setCart_amount(existing.getCart_quantity() * menPage.getMen_price());
                cartRepo.save(existing);
            } else {
                CartPage cartPage = new CartPage();
                cartPage.setCartId(id);
                cartPage.setCartCategory("men");   // ✅ important
                cartPage.setCart_name(menPage.getMen_name());
                cartPage.setCart_image(menPage.getMen_image());
                cartPage.setCart_quantity(1);
                cartPage.setCart_amount(menPage.getMen_price());
                cartRepo.save(cartPage);
            }
        }
        return "redirect:/shop/men";
    }

    @GetMapping("/women_add_to_cart/{id}")
    public String addToCartWomen(@PathVariable Long id) {
        WomenPage womenPage = womenRepo.findById(id).orElse(null);
        if (womenPage != null) {
            CartPage existing = cartRepo.findByCartIdAndCartCategory(id, "women");
            if (existing != null) {
                existing.setCart_quantity(existing.getCart_quantity() + 1);
                existing.setCart_amount(existing.getCart_quantity() * womenPage.getWomen_price());
                cartRepo.save(existing);
            } else {
                CartPage cartPage = new CartPage();
                cartPage.setCartId(id);
                cartPage.setCartCategory("women");   // ✅ important
                cartPage.setCart_name(womenPage.getWomen_name());
                cartPage.setCart_image(womenPage.getWomen_image());
                cartPage.setCart_quantity(1);
                cartPage.setCart_amount(womenPage.getWomen_price());
                cartRepo.save(cartPage);
            }
        }
        return "redirect:/shop/women";
    }

    @GetMapping("/kid_add_to_cart/{id}")
    public String addToCartKid(@PathVariable Long id) {
        KidPage kidPage = kidRepo.findById(id).orElse(null);
        if (kidPage != null) {
            CartPage existing = cartRepo.findByCartIdAndCartCategory(id, "kid");
            if (existing != null) {
                existing.setCart_quantity(existing.getCart_quantity() + 1);
                existing.setCart_amount(existing.getCart_quantity() * kidPage.getKid_price());
                cartRepo.save(existing);
            } else {
                CartPage cartPage = new CartPage();
                cartPage.setCartId(id);
                cartPage.setCartCategory("kid");   // ✅ important
                cartPage.setCart_name(kidPage.getKid_name());
                cartPage.setCart_image(kidPage.getKid_image());
                cartPage.setCart_quantity(1);
                cartPage.setCart_amount(kidPage.getKid_price());
                cartRepo.save(cartPage);
            }
        }
        return "redirect:/shop/kid";
    }


    @GetMapping("/cart")
    public String viewCart(Model model) {
        List<CartPage> cartItems = cartRepo.findAll();
        model.addAttribute("cartItems", cartItems);
        return "cartPage";
    }


    @GetMapping("/increase-quantity_trend/{id}")
    public String increaseQuantityTrend(@PathVariable Long id) {
        CartPage item = cartRepo.findById(id).orElse(null);
        if (item != null) {
            item.setCart_quantity(item.getCart_quantity() + 1);

            HomePage homePage = homeRepo.findById(item.getCartId()).orElse(null);
            if (homePage != null) {
                item.setCart_amount(item.getCart_quantity() * homePage.getTrend_price());
                cartRepo.save(item);
            }
        }
        return "redirect:/cart";
    }


    @GetMapping("/increase-quantity_men/{id}")
    public String increaseQuantityMen(@PathVariable Long id) {
        CartPage item = cartRepo.findById(id).orElse(null);
        if (item != null) {
            item.setCart_quantity(item.getCart_quantity() + 1);

            MenPage menPage = menRepo.findById(item.getCartId()).orElse(null);
            if (menPage != null) {
                item.setCart_amount(item.getCart_quantity() * menPage.getMen_price());
                cartRepo.save(item);
            }
        }
        return "redirect:/cart";
    }

    @GetMapping("/increase-quantity_women/{id}")
    public String increaseQuantityWomen(@PathVariable Long id) {
        CartPage item = cartRepo.findById(id).orElse(null);
        if (item != null) {
            item.setCart_quantity(item.getCart_quantity() + 1);

            WomenPage womenPage = womenRepo.findById(item.getCartId()).orElse(null);
            if (womenPage != null) {
                item.setCart_amount(item.getCart_quantity() * womenPage.getWomen_price());
                cartRepo.save(item);
            }
        }
        return "redirect:/cart";
    }

    @GetMapping("/increase-quantity_kid/{id}")
    public String increaseQuantityKid(@PathVariable Long id) {
        CartPage item = cartRepo.findById(id).orElse(null);
        if (item != null) {
            item.setCart_quantity(item.getCart_quantity() + 1);

            KidPage kidPage = kidRepo.findById(item.getCartId()).orElse(null);
            if (kidPage != null) {
                item.setCart_amount(item.getCart_quantity() * kidPage.getKid_price());
                cartRepo.save(item);
            }
        }
        return "redirect:/cart";
    }

    @GetMapping("/cart/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        cartRepo.deleteById(id);
        return "redirect:/cart";
    }

    @GetMapping("/cart/confirmation")
    public String orderConfirmationPage(Model model) {
        model.addAttribute("message", "Order placed successfully!");
        return "orderPage";  // You can create this page or redirect elsewhere
    }
}
