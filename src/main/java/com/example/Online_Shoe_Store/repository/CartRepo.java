package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.CartPage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepo extends JpaRepository<CartPage, Long> {

    public CartPage findByCartIdAndCartCategory(Long cartId, String cartCategory);
}
