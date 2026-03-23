package com.shopsphere.model;

public class CartItem {
    private String productId, productName, imageUrl;
    private double price;
    private int quantity;

    public CartItem() {}
    public CartItem(String productId, String productName, double price, int quantity, String imageUrl) {
        this.productId = productId; this.productName = productName;
        this.price = price; this.quantity = quantity; this.imageUrl = imageUrl;
    }

    public String getProductId() { return productId; } public void setProductId(String v) { productId = v; }
    public String getProductName() { return productName; } public void setProductName(String v) { productName = v; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String v) { imageUrl = v; }
    public double getPrice() { return price; } public void setPrice(double v) { price = v; }
    public int getQuantity() { return quantity; } public void setQuantity(int v) { quantity = v; }

    public static CartItemBuilder builder() { return new CartItemBuilder(); }
    public static class CartItemBuilder {
        private String productId, productName, imageUrl;
        private double price;
        private int quantity;
        public CartItemBuilder productId(String v) { productId = v; return this; }
        public CartItemBuilder productName(String v) { productName = v; return this; }
        public CartItemBuilder imageUrl(String v) { imageUrl = v; return this; }
        public CartItemBuilder price(double v) { price = v; return this; }
        public CartItemBuilder quantity(int v) { quantity = v; return this; }
        public CartItem build() { return new CartItem(productId, productName, price, quantity, imageUrl); }
    }
}
