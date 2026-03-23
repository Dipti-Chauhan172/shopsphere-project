package com.shopsphere.service;

import com.shopsphere.model.Order;
import com.shopsphere.model.User;
import java.util.List;

public interface OrderService {
    Order placeOrder(String userId, User.Address shippingAddress, String paymentMethod);
    List<Order> getUserOrders(String userId);
    Order getOrderById(String orderId);
    Order updateOrderStatus(String orderId, String status);
    List<Order> getAllOrders();
}
