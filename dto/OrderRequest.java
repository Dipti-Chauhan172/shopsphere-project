package com.shopsphere.dto;
import com.shopsphere.model.User;
public class OrderRequest {
    private User.Address shippingAddress;
    private String paymentMethod;
    public OrderRequest() {}
    public OrderRequest(User.Address shippingAddress, String paymentMethod) { this.shippingAddress = shippingAddress; this.paymentMethod = paymentMethod; }
    public User.Address getShippingAddress() { return shippingAddress; } public void setShippingAddress(User.Address v) { shippingAddress = v; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String v) { paymentMethod = v; }
}
