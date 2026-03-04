package com.example.ecommerce;

import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addProduct(Product product) {
        items.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    public void removeProduct(String id) {
        Product toRemove = null;
        for (Product p : items) {
            if (p.getId().equals(id)) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            items.remove(toRemove);
            System.out.println(toRemove.getName() + " removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            System.out.println("--- Cart Contents ---");
            for (Product p : items) {
                p.showDetails();
            }
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }
}
