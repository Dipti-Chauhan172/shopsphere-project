package com.shopsphere.serviceimpl;

import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.model.*;
import com.shopsphere.repository.*;
import com.shopsphere.service.ReviewService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    public ReviewServiceImpl(ReviewRepository reviewRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }


    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    private String resolveUserId(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"))
                .getId();
    }

    @Override
    public Review addReview(String productId, String userEmail, String userName, int rating, String comment) {
        String userId = resolveUserId(userEmail);
        Review review = Review.builder()
                .productId(productId).userId(userId)
                .userName(userName).rating(rating)
                .comment(comment).createdAt(LocalDateTime.now()).build();

        Review savedReview = reviewRepository.save(review);

        // Query after save to ensure the new review is included in the count/average
        List<Review> reviews = reviewRepository.findByProductId(productId);
        // If the saved review is somehow not yet visible (non-RS MongoDB), include it manually
        boolean alreadyIncluded = reviews.stream().anyMatch(r -> savedReview.getId().equals(r.getId()));
        if (!alreadyIncluded) {
            reviews = new java.util.ArrayList<>(reviews);
            reviews.add(savedReview);
        }
        final List<Review> finalReviews = reviews;
        double avg = finalReviews.stream().mapToInt(Review::getRating).average().orElse(0);
        productRepository.findById(productId).ifPresent(p -> {
            p.setAverageRating(Math.round(avg * 10.0) / 10.0);
            p.setTotalReviews(finalReviews.size());
            productRepository.save(p);
        });

        return savedReview;
    }

    @Override
    public List<Review> getProductReviews(String productId) {
        return reviewRepository.findByProductId(productId);
    }

    @Override
    public void deleteReview(String userEmail, String productId) {
        String userId = resolveUserId(userEmail);
        reviewRepository.deleteByProductIdAndUserId(productId, userId);
    }
}
