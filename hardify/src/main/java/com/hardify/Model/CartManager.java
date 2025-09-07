package com.hardify.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartManager {
    private static final List<Map<String, Object>> cartItems = new ArrayList<>();

    public static void addToCart(Map<String, Object> product) {
        cartItems.add(product);
    }

    public static List<Map<String, Object>> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public static void clearCart() {
        cartItems.clear();
    }

    public static void removeFromCart(String productName) {
        cartItems.removeIf(item -> productName.equals(item.get("Name")));
    }

}
