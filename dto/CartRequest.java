package com.shopsphere.dto;
public class CartRequest {
    private String productId;
    private int quantity;
    public CartRequest() {}
    public CartRequest(String productId, int quantity) { this.productId = productId; this.quantity = quantity; }
    public String getProductId() { return productId; } public void setProductId(String v) { productId = v; }
    public int getQuantity() { return quantity; } public void setQuantity(int v) { quantity = v; }
}
