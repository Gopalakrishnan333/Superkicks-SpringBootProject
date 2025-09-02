package com.example.Online_Shoe_Store.service;

import com.example.Online_Shoe_Store.model.UserPage;
import com.example.Online_Shoe_Store.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Collections;

public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserPage userPage = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("UserPage not found"));

        String role = "ROLE_" + userPage.getRole();
        return new org.springframework.security.core.userdetails.User(userPage.getUsername(), userPage.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority(role)));

    }
}
