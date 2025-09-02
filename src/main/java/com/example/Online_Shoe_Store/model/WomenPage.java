package com.example.Online_Shoe_Store.model;

import jakarta.persistence.*;

@Entity
@Table(name = "womens")
public class WomenPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String women_name;
    private double women_price;
    private String women_size;
    private String women_description;
    private String women_image;

    // Getters and setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWomen_name() {
        return women_name;
    }

    public void setWomen_name(String women_name) {
        this.women_name = women_name;
    }

    public double getWomen_price() {
        return women_price;
    }

    public void setWomen_price(double women_price) {
        this.women_price = women_price;
    }

    public String getWomen_size() {
        return women_size;
    }

    public void setWomen_size(String women_size) {
        this.women_size = women_size;
    }

    public String getWomen_description() {
        return women_description;
    }

    public void setWomen_description(String women_description) {
        this.women_description = women_description;
    }

    public String getWomen_image() {
        return women_image;
    }

    public void setWomen_image(String women_image) {
        this.women_image = women_image;
    }
}
