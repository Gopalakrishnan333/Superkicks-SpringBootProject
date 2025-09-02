package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.WomenPage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WomenRepo extends JpaRepository<WomenPage, Long> {
}
