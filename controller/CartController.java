package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Cart;
import com.shopsphere.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<Cart>> getCart(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Cart fetched", cartService.getCart(auth.getName())));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Cart>> addToCart(@RequestBody Map<String, Object> body, Authentication auth) {
        String productId = (String) body.get("productId");
        int quantity = (int) body.getOrDefault("quantity", 1);
        return ResponseEntity.ok(ApiResponse.success("Added to cart", cartService.addToCart(auth.getName(), productId, quantity)));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<Cart>> updateCart(
            @PathVariable String productId,
            @RequestBody Map<String, Integer> body, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Cart updated", cartService.updateCartItem(auth.getName(), productId, body.get("quantity"))));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", null));
    }
}
