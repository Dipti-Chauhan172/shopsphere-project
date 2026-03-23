package com.shopsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.util.List;

public class ProductRequest {
    @NotBlank private String name;
    private String description;
    @Positive private double price;
    private double discountPrice;
    @NotBlank private String category;
    private String subCategory;
    private List<String> images;
    private int stock;
    private String brand;
    private List<String> tags, healthTags;
    private String healthCategory;
    private boolean featured;
    public ProductRequest() {}
    public String getName() { return name; } public void setName(String v) { name = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public double getPrice() { return price; } public void setPrice(double v) { price = v; }
    public double getDiscountPrice() { return discountPrice; } public void setDiscountPrice(double v) { discountPrice = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getSubCategory() { return subCategory; } public void setSubCategory(String v) { subCategory = v; }
    public List<String> getImages() { return images; } public void setImages(List<String> v) { images = v; }
    public int getStock() { return stock; } public void setStock(int v) { stock = v; }
    public String getBrand() { return brand; } public void setBrand(String v) { brand = v; }
    public List<String> getTags() { return tags; } public void setTags(List<String> v) { tags = v; }
    public List<String> getHealthTags() { return healthTags; } public void setHealthTags(List<String> v) { healthTags = v; }
    public String getHealthCategory() { return healthCategory; } public void setHealthCategory(String v) { healthCategory = v; }
    public boolean isFeatured() { return featured; } public void setFeatured(boolean v) { featured = v; }
}
