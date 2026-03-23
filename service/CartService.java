package com.shopsphere.service;

import com.shopsphere.model.Cart;

public interface CartService {
    Cart getCart(String userId);
    Cart addToCart(String userId, String productId, int quantity);
    Cart updateCartItem(String userId, String productId, int quantity);
    Cart removeFromCart(String userId, String productId);
    void clearCart(String userId);
}
