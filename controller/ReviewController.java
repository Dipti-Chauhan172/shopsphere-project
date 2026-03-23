package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Review;
import com.shopsphere.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    private final ReviewService reviewService;

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<List<Review>>> getReviews(@PathVariable String productId) {
        return ResponseEntity.ok(ApiResponse.success("Reviews fetched", reviewService.getProductReviews(productId)));
    }

    @PostMapping("/{productId}")
    public ResponseEntity<ApiResponse<Review>> addReview(
            @PathVariable String productId,
            @RequestBody Map<String, Object> body, Authentication auth) {
        int rating = (int) body.get("rating");
        String comment = (String) body.get("comment");
        String userName = (String) body.getOrDefault("userName", auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Review added!", reviewService.addReview(productId, auth.getName(), userName, rating, comment)));
    }
}
