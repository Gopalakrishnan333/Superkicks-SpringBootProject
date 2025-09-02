package com.example.Online_Shoe_Store.model;

import jakarta.persistence.*;

@Entity
@Table(name = "carts")
public class CartPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cartId;
    private String cart_name;
    private int cart_quantity;
    private String cart_image;
    private double cart_amount;
    private String cart_checkout;
    private  String cartCategory;

    /* --- GETTERS AND SETTERS --- */

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public String getCart_name() {
        return cart_name;
    }

    public void setCart_name(String cart_name) {
        this.cart_name = cart_name;
    }

    public int getCart_quantity() {
        return cart_quantity;
    }

    public void setCart_quantity(int cart_quantity) {
        this.cart_quantity = cart_quantity;
    }

    public String getCart_image() {
        return cart_image;
    }

    public void setCart_image(String cart_image) {
        this.cart_image = cart_image;
    }

    public double getCart_amount() {
        return cart_amount;
    }

    public void setCart_amount(double cart_amount) {
        this.cart_amount = cart_amount;
    }

    public String getCart_checkout() {
        return cart_checkout;
    }

    public void setCart_checkout(String cart_checkout) {
        this.cart_checkout = cart_checkout;
    }

    public String getCartCategory() {
        return cartCategory;
    }

    public void setCartCategory(String cartCategory) {
        this.cartCategory = cartCategory;
    }
}
