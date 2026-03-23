package com.shopsphere.serviceimpl;

import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.*;
import com.shopsphere.repository.*;
import com.shopsphere.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    public OrderServiceImpl(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }


    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional // Requires MongoDB replica set; remove if using standalone mongod
    public Order placeOrder(String userEmail, User.Address shippingAddress, String paymentMethod) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart is empty"));

        if (cart.getItems().isEmpty()) throw new RuntimeException("Cart is empty");

        Order order = Order.builder()
                .userId(user.getId()).userName(user.getName()).userEmail(user.getEmail())
                .items(cart.getItems()).totalAmount(cart.getTotalAmount())
                .finalAmount(cart.getTotalAmount())
                .shippingAddress(shippingAddress)
                .paymentMethod(paymentMethod)
                .paymentStatus("UNPAID").orderStatus("PLACED").status("PENDING")
                .trackingNumber("TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now())
                .build();

        orderRepository.save(order);
        cartRepository.deleteByUserId(user.getId());
        return order;
    }

    @Override
    public List<Order> getUserOrders(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    @Override
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));
    }

    @Override
    public Order updateOrderStatus(String orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        order.setOrderStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
