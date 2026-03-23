package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Order;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    public PaymentController(PaymentService paymentService, OrderRepository orderRepository) {
        this.paymentService = paymentService;
        this.orderRepository = orderRepository;
    }


    private final PaymentService paymentService;
    private final OrderRepository orderRepository;

    @PostMapping("/stripe/create-intent")
    public ResponseEntity<ApiResponse<Map<String, String>>> createStripeIntent(
            @RequestBody Map<String, Object> body) {
        double amount = Double.parseDouble(body.get("amount").toString());
        String currency = (String) body.getOrDefault("currency", "inr");
        Map<String, String> result = paymentService.createStripePaymentIntent(amount, currency);
        return ResponseEntity.ok(ApiResponse.success("Stripe payment intent created", result));
    }

    @PostMapping("/stripe/verify")
    public ResponseEntity<ApiResponse<String>> verifyStripe(@RequestBody Map<String, String> body) {
        boolean verified = paymentService.verifyStripePayment(body.get("paymentIntentId"));
        if (verified) {
            updateOrderPayment(body.get("orderId"), "PAID", body.get("paymentIntentId"));
            return ResponseEntity.ok(ApiResponse.success("Payment verified!", "SUCCESS"));
        }
        return ResponseEntity.ok(ApiResponse.error("Payment verification failed"));
    }

    @PostMapping("/razorpay/create-order")
    public ResponseEntity<ApiResponse<Map<String, String>>> createRazorpayOrder(
            @RequestBody Map<String, Object> body) {
        double amount = Double.parseDouble(body.get("amount").toString());
        String currency = (String) body.getOrDefault("currency", "INR");
        String receipt = "order_" + System.currentTimeMillis();
        Map<String, String> result = paymentService.createRazorpayOrder(amount, currency, receipt);
        return ResponseEntity.ok(ApiResponse.success("Razorpay order created", result));
    }

    @PostMapping("/razorpay/verify")
    public ResponseEntity<ApiResponse<String>> verifyRazorpay(@RequestBody Map<String, String> body) {
        boolean verified = paymentService.verifyRazorpaySignature(
                body.get("razorpay_order_id"),
                body.get("razorpay_payment_id"),
                body.get("razorpay_signature"));
        if (verified) {
            updateOrderPayment(body.get("orderId"), "PAID", body.get("razorpay_payment_id"));
            return ResponseEntity.ok(ApiResponse.success("Payment verified!", "SUCCESS"));
        }
        return ResponseEntity.ok(ApiResponse.error("Payment verification failed"));
    }

    @PostMapping("/cod/confirm")
    public ResponseEntity<ApiResponse<String>> confirmCOD(@RequestBody Map<String, String> body) {
        updateOrderPayment(body.get("orderId"), "UNPAID", "COD");
        return ResponseEntity.ok(ApiResponse.success("COD order confirmed!", "SUCCESS"));
    }

    private void updateOrderPayment(String orderId, String paymentStatus, String paymentId) {
        if (orderId == null) return;
        orderRepository.findById(orderId).ifPresent(order -> {
            order.setPaymentStatus(paymentStatus);
            order.setPaymentId(paymentId);
            if ("PAID".equals(paymentStatus)) {
                order.setStatus("CONFIRMED");
            }
            orderRepository.save(order);
        });
    }
}
