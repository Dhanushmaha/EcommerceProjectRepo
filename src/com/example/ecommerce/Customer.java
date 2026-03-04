package com.example.ecommerce;

public class Customer {
    private String id;
    private String name;
    private Cart cart;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.cart = new Cart();
    }

    public Cart getCart() {
        return cart;
    }

    public void showDetails() {
        System.out.println("Customer ID: " + id + " | Name: " + name);
    }
}

