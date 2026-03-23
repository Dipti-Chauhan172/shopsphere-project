package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Wishlist;
import com.shopsphere.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    private final WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<ApiResponse<Wishlist>> getWishlist(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Wishlist fetched", wishlistService.getWishlist(auth.getName())));
    }

    @PostMapping("/{productId}")
    public ResponseEntity<ApiResponse<Wishlist>> toggle(@PathVariable String productId, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Wishlist updated", wishlistService.toggleWishlist(auth.getName(), productId)));
    }
}
