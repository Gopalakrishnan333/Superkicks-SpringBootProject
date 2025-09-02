package com.example.Online_Shoe_Store.repository;

import com.example.Online_Shoe_Store.model.MenPage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenRepo  extends JpaRepository<MenPage, Long> {
}
