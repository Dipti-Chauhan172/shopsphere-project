package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "products")
public class Product {
    @Id private String id;
    private String name, description, category, subCategory, brand, healthCategory;
    private double price, discountPrice;
    private double averageRating = 0.0;
    private int stock, totalReviews = 0;
    private List<String> images, tags, healthTags, relatedProductIds;
    private boolean active = true, featured = false;
    private LocalDateTime createdAt, updatedAt;

    public Product() {}

    public String getId() { return id; } public void setId(String v) { id = v; }
    public String getName() { return name; } public void setName(String v) { name = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getSubCategory() { return subCategory; } public void setSubCategory(String v) { subCategory = v; }
    public String getBrand() { return brand; } public void setBrand(String v) { brand = v; }
    public String getHealthCategory() { return healthCategory; } public void setHealthCategory(String v) { healthCategory = v; }
    public double getPrice() { return price; } public void setPrice(double v) { price = v; }
    public double getDiscountPrice() { return discountPrice; } public void setDiscountPrice(double v) { discountPrice = v; }
    public double getAverageRating() { return averageRating; } public void setAverageRating(double v) { averageRating = v; }
    public int getStock() { return stock; } public void setStock(int v) { stock = v; }
    public int getTotalReviews() { return totalReviews; } public void setTotalReviews(int v) { totalReviews = v; }
    public List<String> getImages() { return images; } public void setImages(List<String> v) { images = v; }
    public List<String> getTags() { return tags; } public void setTags(List<String> v) { tags = v; }
    public List<String> getHealthTags() { return healthTags; } public void setHealthTags(List<String> v) { healthTags = v; }
    public List<String> getRelatedProductIds() { return relatedProductIds; } public void setRelatedProductIds(List<String> v) { relatedProductIds = v; }
    public boolean isActive() { return active; } public void setActive(boolean v) { active = v; }
    public boolean isFeatured() { return featured; } public void setFeatured(boolean v) { featured = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { updatedAt = v; }
}
