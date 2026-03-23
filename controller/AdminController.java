package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.model.*;
import com.shopsphere.repository.*;
import com.shopsphere.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    public AdminController(ProductService productService, OrderService orderService, UserRepository userRepository, OrderRepository orderRepository, ProductRepository productRepository) {
        this.productService = productService;
        this.orderService = orderService;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }


    private final ProductService productService;
    private final OrderService orderService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStats>> getDashboard() {
        long totalUsers = userRepository.count();
        long totalProducts = productRepository.countByActiveTrue();
        List<Order> orders = orderService.getAllOrders();
        double revenue = orders.stream()
                .filter(o -> "DELIVERED".equals(o.getStatus())
                        && ("PAID".equals(o.getPaymentStatus()) || "COD".equals(o.getPaymentMethod())))
                .mapToDouble(Order::getFinalAmount).sum();
        long pending = orderRepository.countByStatus("PENDING");
        long delivered = orderRepository.countByStatus("DELIVERED");

        DashboardStats stats = new DashboardStats(totalUsers, totalProducts,
                orders.size(), revenue, pending, delivered);
        return ResponseEntity.ok(ApiResponse.success("Dashboard stats", stats));
    }

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Product created", productService.createProduct(request)));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable String id, @RequestBody ProductRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Product updated", productService.updateProduct(id, request)));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product deleted", null));
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
        return ResponseEntity.ok(ApiResponse.success("All orders", orderService.getAllOrders()));
    }

    @PutMapping("/orders/{orderId}/status")
    public ResponseEntity<ApiResponse<Order>> updateOrderStatus(
            @PathVariable String orderId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.success("Order updated",
                orderService.updateOrderStatus(orderId, body.get("status"))));
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success("All users", userRepository.findAll()));
    }

    @PutMapping("/users/{userId}/toggle")
    public ResponseEntity<ApiResponse<User>> toggleUser(@PathVariable String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(!user.isActive());
        return ResponseEntity.ok(ApiResponse.success("User status updated", userRepository.save(user)));
    }
}
