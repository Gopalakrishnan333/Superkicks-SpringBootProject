package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.UserPage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserPage, Long> {

    Optional<UserPage> findByUsername(String username);
}
