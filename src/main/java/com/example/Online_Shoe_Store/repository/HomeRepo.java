package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.HomePage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeRepo extends JpaRepository<HomePage, Long> {
}
