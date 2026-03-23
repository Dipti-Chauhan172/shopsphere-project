package com.shopsphere.service;

import com.shopsphere.dto.ProductRequest;
import com.shopsphere.model.Product;
import com.shopsphere.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    private final ProductRepository productRepository;

    public Page<Product> getAllProducts(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return productRepository.findByActiveTrue(pageable);
    }

    public Page<Product> getByCategory(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return productRepository.findByCategoryAndActiveTrue(category, pageable);
    }

    public Page<Product> searchProducts(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByNameContainingIgnoreCaseAndActiveTrue(keyword, pageable);
    }

    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getFeaturedProducts() {
        return productRepository.findByFeaturedTrueAndActiveTrue();
    }

    public Product createProduct(ProductRequest request) {
        Product product = mapToProduct(new Product(), request);
        return productRepository.save(product);
    }

    public Product updateProduct(String id, ProductRequest request) {
        Product product = getProductById(id);
        mapToProduct(product, request);
        product.setUpdatedAt(LocalDateTime.now());
        return productRepository.save(product);
    }

    public void deleteProduct(String id) {
        Product product = getProductById(id);
        product.setActive(false);
        productRepository.save(product);
    }

    // AI Recommendation: Get related products by category
    public List<Product> getRecommendations(String productId) {
        Product product = getProductById(productId);
        return productRepository.findByCategoryAndActiveTrueAndIdNot(product.getCategory(), productId)
                .stream().limit(6).toList();
    }

    // Smart Health Shopping Mode
    public List<Product> getHealthBasedRecommendations(String healthCategory) {
        return productRepository.findByHealthCategoryAndActiveTrue(healthCategory);
    }

    private Product mapToProduct(Product product, ProductRequest req) {
        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setPrice(req.getPrice());
        product.setDiscountPrice(req.getDiscountPrice());
        product.setCategory(req.getCategory());
        product.setSubCategory(req.getSubCategory());
        product.setImages(req.getImages());
        product.setStock(req.getStock());
        product.setBrand(req.getBrand());
        product.setTags(req.getTags());
        product.setFeatured(req.isFeatured());
        product.setHealthCategory(req.getHealthCategory());
        if (product.getCreatedAt() == null) {
            product.setCreatedAt(LocalDateTime.now());
        }
        product.setUpdatedAt(LocalDateTime.now());
        return product;
    }
}
