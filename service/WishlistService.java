package com.shopsphere.service;

import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.Wishlist;
import com.shopsphere.repository.UserRepository;
import com.shopsphere.repository.WishlistRepository;
import org.springframework.stereotype.Service;

@Service
public class WishlistService {
    public WishlistService(WishlistRepository wishlistRepository, UserRepository userRepository) {
        this.wishlistRepository = wishlistRepository;
        this.userRepository = userRepository;
    }


    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;

    private String resolveUserId(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"))
                .getId();
    }

    public Wishlist getWishlist(String email) {
        String userId = resolveUserId(email);
        return wishlistRepository.findByUserId(userId).orElseGet(() -> {
            Wishlist w = new Wishlist();
            w.setUserId(userId);
            return wishlistRepository.save(w);
        });
    }

    public Wishlist toggleWishlist(String email, String productId) {
        Wishlist wishlist = getWishlist(email);
        if (wishlist.getProductIds().contains(productId)) {
            wishlist.getProductIds().remove(productId);
        } else {
            wishlist.getProductIds().add(productId);
        }
        return wishlistRepository.save(wishlist);
    }
}
