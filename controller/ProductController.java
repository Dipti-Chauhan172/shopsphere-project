package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.model.Product;
import com.shopsphere.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<Product>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy) {
        return ResponseEntity.ok(ApiResponse.success("Products fetched", productService.getAllProducts(page, size, sortBy)));
    }

    @GetMapping("/featured")
    public ResponseEntity<ApiResponse<List<Product>>> getFeatured() {
        return ResponseEntity.ok(ApiResponse.success("Featured products", productService.getFeaturedProducts()));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<Page<Product>>> getByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(ApiResponse.success("Products by category", productService.getByCategory(category, page, size)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<Product>>> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return ResponseEntity.ok(ApiResponse.success("Search results", productService.searchProducts(keyword, page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success("Product found", productService.getProductById(id)));
    }

    @GetMapping("/{id}/recommendations")
    public ResponseEntity<ApiResponse<List<Product>>> getRecommendations(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success("Recommendations", productService.getRecommendations(id)));
    }

    @GetMapping("/health/{healthCategory}")
    public ResponseEntity<ApiResponse<List<Product>>> getHealthProducts(@PathVariable String healthCategory) {
        return ResponseEntity.ok(ApiResponse.success("Health products", productService.getHealthBasedRecommendations(healthCategory)));
    }
}
