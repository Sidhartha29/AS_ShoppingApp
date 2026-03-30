package com.example.shoppingapplication;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final List<Product> cartItems = new ArrayList<>();

    public static void addItem(Product product) {
        cartItems.add(product);
    }

    public static int getCount() {
        return cartItems.size();
    }

    public static void clearCart() {
        cartItems.clear();
    }

    public static List<Product> getItems() {
        return cartItems;
    }
}