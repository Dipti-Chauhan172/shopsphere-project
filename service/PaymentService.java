package com.shopsphere.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    @Value("${razorpay.key.id:test_key}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret:test_secret}")
    private String razorpayKeySecret;

    @Value("${stripe.api.key:test_key}")
    private String stripeSecretKey;

    // ─── Stripe (simplified - add stripe SDK later) ───────────
    public Map<String, String> createStripePaymentIntent(double amount, String currency) {
        // TODO: Integrate Stripe SDK - add stripe dependency to pom.xml
        Map<String, String> result = new HashMap<>();
        result.put("clientSecret", "stripe_test_" + System.currentTimeMillis());
        result.put("paymentIntentId", "pi_test_" + System.currentTimeMillis());
        log.info("Stripe payment intent created for amount: {}", amount);
        return result;
    }

    public boolean verifyStripePayment(String paymentIntentId) {
        // TODO: Replace with real Stripe SDK verification once stripe-java dependency is added
        // Until then, reject all verification requests to prevent fraudulent order confirmation
        if (paymentIntentId == null || paymentIntentId.startsWith("pi_test_")) {
            log.warn("Stripe verification skipped — SDK not yet integrated. paymentIntentId={}", paymentIntentId);
            return false;
        }
        log.info("Verifying Stripe payment: {}", paymentIntentId);
        return false;
    }

    // ─── Razorpay (simplified - add razorpay SDK later) ──────
    public Map<String, String> createRazorpayOrder(double amount, String currency, String receipt) {
        // TODO: Integrate Razorpay SDK - add razorpay dependency to pom.xml
        Map<String, String> result = new HashMap<>();
        result.put("orderId", "order_test_" + System.currentTimeMillis());
        result.put("amount", String.valueOf(amount));
        result.put("currency", currency);
        result.put("keyId", razorpayKeyId);
        log.info("Razorpay order created for amount: {}", amount);
        return result;
    }

    public boolean verifyRazorpaySignature(String orderId, String paymentId, String signature) {
        try {
            String payload = orderId + "|" + paymentId;
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(
                razorpayKeySecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);
            byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            boolean valid = sb.toString().equals(signature);
            log.info("Razorpay signature verification for paymentId={}: {}", paymentId, valid);
            return valid;
        } catch (Exception e) {
            log.error("Razorpay signature verification failed", e);
            return false;
        }
    }
}
