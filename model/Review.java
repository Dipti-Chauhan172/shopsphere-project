package com.shopsphere.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "reviews")
public class Review {
    @Id private String id;
    private String productId, userId, userName, comment;
    private int rating;
    private boolean verified = false;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Review() {}
    public Review(String id, String productId, String userId, String userName, int rating, String comment, boolean verified, LocalDateTime createdAt) {
        this.id = id; this.productId = productId; this.userId = userId; this.userName = userName;
        this.rating = rating; this.comment = comment; this.verified = verified; this.createdAt = createdAt;
    }

    public String getId() { return id; } public void setId(String v) { id = v; }
    public String getProductId() { return productId; } public void setProductId(String v) { productId = v; }
    public String getUserId() { return userId; } public void setUserId(String v) { userId = v; }
    public String getUserName() { return userName; } public void setUserName(String v) { userName = v; }
    public String getComment() { return comment; } public void setComment(String v) { comment = v; }
    public int getRating() { return rating; } public void setRating(int v) { rating = v; }
    public boolean isVerified() { return verified; } public void setVerified(boolean v) { verified = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }

    public static ReviewBuilder builder() { return new ReviewBuilder(); }
    public static class ReviewBuilder {
        private String id, productId, userId, userName, comment;
        private int rating;
        private boolean verified = false;
        private LocalDateTime createdAt = LocalDateTime.now();
        public ReviewBuilder id(String v) { id = v; return this; }
        public ReviewBuilder productId(String v) { productId = v; return this; }
        public ReviewBuilder userId(String v) { userId = v; return this; }
        public ReviewBuilder userName(String v) { userName = v; return this; }
        public ReviewBuilder comment(String v) { comment = v; return this; }
        public ReviewBuilder rating(int v) { rating = v; return this; }
        public ReviewBuilder verified(boolean v) { verified = v; return this; }
        public ReviewBuilder createdAt(LocalDateTime v) { createdAt = v; return this; }
        public Review build() { return new Review(id, productId, userId, userName, rating, comment, verified, createdAt); }
    }
}
