package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "carts")
public class Cart {
    @Id private String id;
    private String userId;
    private List<CartItem> items = new ArrayList<>();
    private double totalAmount = 0.0;
    private LocalDateTime updatedAt;

    public Cart() {}
    public Cart(String id, String userId, List<CartItem> items, double totalAmount, LocalDateTime updatedAt) {
        this.id = id; this.userId = userId;
        this.items = items != null ? items : new ArrayList<>();
        this.totalAmount = totalAmount; this.updatedAt = updatedAt;
    }

    public String getId() { return id; } public void setId(String v) { id = v; }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public List<CartItem> getItems() { return items; } public void setItems(List<CartItem> v) { items = v; }
    public double getTotalAmount() { return totalAmount; } public void setTotalAmount(double v) { totalAmount = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { updatedAt = v; }

    public static CartBuilder builder() { return new CartBuilder(); }
    public static class CartBuilder {
        private String id, userId;
        private List<CartItem> items = new ArrayList<>();
        private double totalAmount = 0.0;
        private LocalDateTime updatedAt;
        public CartBuilder id(String v) { id = v; return this; }
        public CartBuilder userId(String v) { userId = v; return this; }
        public CartBuilder items(List<CartItem> v) { items = v; return this; }
        public CartBuilder totalAmount(double v) { totalAmount = v; return this; }
        public CartBuilder updatedAt(LocalDateTime v) { updatedAt = v; return this; }
        public Cart build() { return new Cart(id, userId, items, totalAmount, updatedAt); }
    }
}
