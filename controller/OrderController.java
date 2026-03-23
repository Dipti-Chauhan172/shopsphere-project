package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Order;
import com.shopsphere.model.User;
import com.shopsphere.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> placeOrder(@RequestBody Map<String, Object> body, Authentication auth) {
        @SuppressWarnings("unchecked")
        Map<String, String> addr = (Map<String, String>) body.get("shippingAddress");
        if (addr == null) {
            return ResponseEntity.badRequest().body(ApiResponse.error("shippingAddress is required"));
        }
        User.Address address = new User.Address();
        address.setStreet(addr.get("street"));
        address.setCity(addr.get("city"));
        address.setState(addr.get("state"));
        address.setPincode(addr.get("pincode"));
        String paymentMethod = (String) body.getOrDefault("paymentMethod", "COD");
        return ResponseEntity.ok(ApiResponse.success("Order placed!", orderService.placeOrder(auth.getName(), address, paymentMethod)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getUserOrders(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Orders fetched", orderService.getUserOrders(auth.getName())));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<Order>> getOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(ApiResponse.success("Order found", orderService.getOrderById(orderId)));
    }
}
