package com.shopsphere.repository;

import com.shopsphere.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByProductId(String productId);
    List<Review> findByUserId(String userId);
    boolean existsByProductIdAndUserId(String productId, String userId);
    void deleteByProductIdAndUserId(String productId, String userId);
}
