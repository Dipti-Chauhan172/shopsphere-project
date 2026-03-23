package com.shopsphere.repository;

import com.shopsphere.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {
    Page<Product> findByActiveTrue(Pageable pageable);
    Page<Product> findByCategoryAndActiveTrue(String category, Pageable pageable);
    Page<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);
    List<Product> findByFeaturedTrueAndActiveTrue();
    List<Product> findByCategoryAndActiveTrueAndIdNot(String category, String id);
    List<Product> findByHealthCategoryAndActiveTrue(String healthCategory);
    long countByActiveTrue();
}
