package com.shopsphere.serviceimpl;

import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.*;
import com.shopsphere.repository.*;
import com.shopsphere.service.CartService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class CartServiceImpl implements CartService {
    public CartServiceImpl(CartRepository cartRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }


    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    private String resolveUserId(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"))
                .getId();
    }

    @Override
    public Cart getCart(String email) {
        String userId = resolveUserId(email);
        return cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart newCart = Cart.builder().userId(userId).items(new ArrayList<>()).totalAmount(0).build();
            return cartRepository.save(newCart);
        });
    }

    @Override
    public Cart addToCart(String email, String productId, int quantity) {
        String userId = resolveUserId(email);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Cart cart = cartRepository.findByUserId(userId).orElse(
                Cart.builder().userId(userId).items(new ArrayList<>()).totalAmount(0).build());

        List<CartItem> items = cart.getItems();
        Optional<CartItem> existing = items.stream()
                .filter(i -> i.getProductId().equals(productId)).findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
        } else {
            double price = product.getDiscountPrice() > 0 ? product.getDiscountPrice() : product.getPrice();
            CartItem item = CartItem.builder()
                    .productId(product.getId()).productName(product.getName())
                    .price(price).quantity(quantity)
                    .imageUrl(product.getImages() != null && !product.getImages().isEmpty()
                            ? product.getImages().get(0) : "")
                    .build();
            items.add(item);
        }

        cart.setItems(items);
        cart.setTotalAmount(items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum());
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    @Override
    public Cart updateCartItem(String email, String productId, int quantity) {
        String userId = resolveUserId(email);
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        if (quantity <= 0) {
            cart.getItems().removeIf(i -> i.getProductId().equals(productId));
        } else {
            cart.getItems().stream()
                    .filter(i -> i.getProductId().equals(productId))
                    .findFirst().ifPresent(i -> i.setQuantity(quantity));
        }

        cart.setTotalAmount(cart.getItems().stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum());
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    @Override
    public Cart removeFromCart(String email, String productId) {
        String userId = resolveUserId(email);
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        cart.getItems().removeIf(i -> i.getProductId().equals(productId));
        cart.setTotalAmount(cart.getItems().stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum());
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    @Override
    public void clearCart(String email) {
        String userId = resolveUserId(email);
        cartRepository.deleteByUserId(userId);
    }
}
