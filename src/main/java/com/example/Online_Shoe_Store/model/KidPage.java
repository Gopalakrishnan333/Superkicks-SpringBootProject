package com.example.Online_Shoe_Store.model;

import jakarta.persistence.*;

@Entity
@Table(name = "kids")
public class KidPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kid_name;
    private double kid_price;
    private String kid_size;
    private String kid_description;
    private String kid_image;

    /* --- GETTERS AND SETTERS --- */

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKid_name() {
        return kid_name;
    }

    public void setKid_name(String kid_name) {
        this.kid_name = kid_name;
    }

    public double getKid_price() {
        return kid_price;
    }

    public void setKid_price(double kid_price) {
        this.kid_price = kid_price;
    }

    public String getKid_size() {
        return kid_size;
    }

    public void setKid_size(String kid_size) {
        this.kid_size = kid_size;
    }

    public String getKid_description() {
        return kid_description;
    }

    public void setKid_description(String kid_description) {
        this.kid_description = kid_description;
    }

    public String getKid_image() {
        return kid_image;
    }

    public void setKid_image(String kid_image) {
        this.kid_image = kid_image;
    }
}
