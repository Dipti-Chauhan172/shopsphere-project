package com.shopsphere.dto;
import jakarta.validation.constraints.*;
public class ReviewRequest {
    private String productId, comment;
    @Min(1) @Max(5) private int rating;
    public ReviewRequest() {}
    public ReviewRequest(String productId, int rating, String comment) { this.productId = productId; this.rating = rating; this.comment = comment; }
    public String getProductId() { return productId; } public void setProductId(String v) { productId = v; }
    public String getComment() { return comment; } public void setComment(String v) { comment = v; }
    public int getRating() { return rating; } public void setRating(int v) { rating = v; }
}
