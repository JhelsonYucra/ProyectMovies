package com.jhelson.movies.api.dto;

import com.jhelson.movies.model.Review;

import java.time.Instant;

public class ReviewResponse {
    private Long id;
    private String userEmail;
    private int rating;
    private String comment;
    private Instant createdAt;

    public ReviewResponse(Long id, String userEmail, int rating, String comment, Instant createdAt) {
        this.id = id; this.userEmail = userEmail; this.rating = rating;
        this.comment = comment; this.createdAt = createdAt;
    }
    public static ReviewResponse from(Review r) {
        return new ReviewResponse(
                r.getId(),
                r.getUser().getEmail(),
                r.getRating(),
                r.getComment(),
                r.getCreatedAt()
        );
    }
    public Long getId() { return id; }
    public String getUserEmail() { return userEmail; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public Instant getCreatedAt() { return createdAt; }
}
