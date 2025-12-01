package com.jhelson.movies.service;

import com.jhelson.movies.api.dto.ReviewRequest;
import com.jhelson.movies.api.dto.ReviewResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReviewService {
    ReviewResponse add(String userEmail, Long movieId, ReviewRequest req);
    void delete(String requesterEmail, Long reviewId, boolean isAdmin);
    Page<ReviewResponse> list(Long movieId, Pageable pageable);
    Double average(Long movieId);
}
