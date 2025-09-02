package com.example.Online_Shoe_Store.model;

import jakarta.persistence.*;

@Entity
@Table(name = "homes")
public class HomePage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trend_name;
    private double trend_price;
    private String trend_size;
    private String trend_description;
    private String trend_image;


    /* --- GETTERS AND SETTERS --- */

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrend_name() {
        return trend_name;
    }

    public void setTrend_name(String trend_name) {
        this.trend_name = trend_name;
    }


    public double getTrend_price() {
        return trend_price;
    }

    public void setTrend_price(double trend_price) {
        this.trend_price = trend_price;
    }

    public String getTrend_size() {
        return trend_size;
    }

    public void setTrend_size(String trend_size) {
        this.trend_size = trend_size;
    }

    public String getTrend_description() {
        return trend_description;
    }

    public void setTrend_description(String trend_description) {
        this.trend_description = trend_description;
    }

    public String getTrend_image() {
        return trend_image;
    }

    public void setTrend_image(String trend_image) {
        this.trend_image = trend_image;
    }
}
