package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "orders")
public class Order {
    @Id private String id;
    private String userId, userName, userEmail;
    private List<CartItem> items;
    private double totalAmount, discountAmount, finalAmount;
    private String status = "PENDING";
    private String orderStatus = "PLACED";
    private String paymentStatus = "UNPAID";
    private String paymentMethod, paymentId;
    private User.Address shippingAddress;
    private String trackingNumber, cancelReason;
    private LocalDateTime createdAt, updatedAt;

    public Order() {}

    public String getId() { return id; } public void setId(String v) { id = v; }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public String getUserName() { return userName; } public void setUserName(String v) { userName = v; }
    public String getUserEmail() { return userEmail; } public void setUserEmail(String v) { userEmail = v; }
    public List<CartItem> getItems() { return items; } public void setItems(List<CartItem> v) { items = v; }
    public double getTotalAmount() { return totalAmount; } public void setTotalAmount(double v) { totalAmount = v; }
    public double getDiscountAmount() { return discountAmount; } public void setDiscountAmount(double v) { discountAmount = v; }
    public double getFinalAmount() { return finalAmount; } public void setFinalAmount(double v) { finalAmount = v; }
    public String getStatus() { return status; } public void setStatus(String v) { status = v; }
    public String getOrderStatus() { return orderStatus; } public void setOrderStatus(String v) { orderStatus = v; }
    public String getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(String v) { paymentStatus = v; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String v) { paymentMethod = v; }
    public String getPaymentId() { return paymentId; } public void setPaymentId(String v) { paymentId = v; }
    public User.Address getShippingAddress() { return shippingAddress; } public void setShippingAddress(User.Address v) { shippingAddress = v; }
    public String getTrackingNumber() { return trackingNumber; } public void setTrackingNumber(String v) { trackingNumber = v; }
    public String getCancelReason() { return cancelReason; } public void setCancelReason(String v) { cancelReason = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { updatedAt = v; }

    public static OrderBuilder builder() { return new OrderBuilder(); }
    public static class OrderBuilder {
        private String id, userId, userName, userEmail, status = "PENDING", orderStatus = "PLACED";
        private String paymentStatus = "UNPAID", paymentMethod, paymentId, trackingNumber, cancelReason;
        private List<CartItem> items;
        private double totalAmount, discountAmount, finalAmount;
        private User.Address shippingAddress;
        private LocalDateTime createdAt, updatedAt;
        public OrderBuilder id(String v) { id = v; return this; }
        public OrderBuilder userId(String v) { userId = v; return this; }
        public OrderBuilder userName(String v) { userName = v; return this; }
        public OrderBuilder userEmail(String v) { userEmail = v; return this; }
        public OrderBuilder items(List<CartItem> v) { items = v; return this; }
        public OrderBuilder totalAmount(double v) { totalAmount = v; return this; }
        public OrderBuilder discountAmount(double v) { discountAmount = v; return this; }
        public OrderBuilder finalAmount(double v) { finalAmount = v; return this; }
        public OrderBuilder status(String v) { status = v; return this; }
        public OrderBuilder orderStatus(String v) { orderStatus = v; return this; }
        public OrderBuilder paymentStatus(String v) { paymentStatus = v; return this; }
        public OrderBuilder paymentMethod(String v) { paymentMethod = v; return this; }
        public OrderBuilder paymentId(String v) { paymentId = v; return this; }
        public OrderBuilder shippingAddress(User.Address v) { shippingAddress = v; return this; }
        public OrderBuilder trackingNumber(String v) { trackingNumber = v; return this; }
        public OrderBuilder cancelReason(String v) { cancelReason = v; return this; }
        public OrderBuilder createdAt(LocalDateTime v) { createdAt = v; return this; }
        public OrderBuilder updatedAt(LocalDateTime v) { updatedAt = v; return this; }
        public Order build() {
            Order o = new Order();
            o.id = id; o.userId = userId; o.userName = userName; o.userEmail = userEmail;
            o.items = items; o.totalAmount = totalAmount; o.discountAmount = discountAmount;
            o.finalAmount = finalAmount; o.status = status; o.orderStatus = orderStatus;
            o.paymentStatus = paymentStatus; o.paymentMethod = paymentMethod; o.paymentId = paymentId;
            o.shippingAddress = shippingAddress; o.trackingNumber = trackingNumber;
            o.cancelReason = cancelReason; o.createdAt = createdAt; o.updatedAt = updatedAt;
            return o;
        }
    }
}
