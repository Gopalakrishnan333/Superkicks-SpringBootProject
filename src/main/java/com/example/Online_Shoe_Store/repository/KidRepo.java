package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.KidPage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KidRepo extends JpaRepository<KidPage, Long> {
}
