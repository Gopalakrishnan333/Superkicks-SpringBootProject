package com.example.Online_Shoe_Store.model;

import jakarta.persistence.*;

@Entity

@Table(name = "mens")
public class MenPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String men_name;
    private double men_price;
    private String men_size;
    private String men_description;
    private String men_image;

    /* --- GETTERS AND SETTERS --- */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMen_name() {
        return men_name;
    }

    public void setMen_name(String men_name) {
        this.men_name = men_name;
    }

    public double getMen_price() {
        return men_price;
    }

    public void setMen_price(double men_price) {
        this.men_price = men_price;
    }

    public String getMen_size() {
        return men_size;
    }

    public void setMen_size(String men_size) {
        this.men_size = men_size;
    }

    public String getMen_description() {
        return men_description;
    }

    public void setMen_description(String men_description) {
        this.men_description = men_description;
    }

    public String getMen_image() {
        return men_image;
    }

    public void setMen_image(String men_image) {
        this.men_image = men_image;
    }
}
