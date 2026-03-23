package com.shopsphere.service;

import com.shopsphere.model.Review;
import java.util.List;

public interface ReviewService {
    Review addReview(String productId, String userId, String userName, int rating, String comment);
    List<Review> getProductReviews(String productId);
    void deleteReview(String userId, String productId);
}
