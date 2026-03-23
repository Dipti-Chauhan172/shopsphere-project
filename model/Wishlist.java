package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "wishlists")
public class Wishlist {
    @Id private String id;
    private String userId;
    private List<String> productIds = new ArrayList<>();

    public Wishlist() {}

    public String getId() { return id; } public void setId(String v) { id = v; }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public List<String> getProductIds() {
        if (productIds == null) productIds = new ArrayList<>();
        return productIds;
    }
    public void setProductIds(List<String> v) { productIds = v != null ? v : new ArrayList<>(); }
}
