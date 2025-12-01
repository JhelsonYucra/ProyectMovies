package com.jhelson.movies.service.impl;

import com.jhelson.movies.api.dto.ReviewRequest;
import com.jhelson.movies.api.dto.ReviewResponse;
import com.jhelson.movies.model.*;
import com.jhelson.movies.repo.*;
import com.jhelson.movies.service.ReviewService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviews;
    private final MovieRepository movies;
    private final UserRepository users;

    public ReviewServiceImpl(ReviewRepository reviews, MovieRepository movies, UserRepository users) {
        this.reviews = reviews; this.movies = movies; this.users = users;
    }

    @Override
    public ReviewResponse add(String userEmail, Long movieId, ReviewRequest req) {
        Movie movie = movies.findById(movieId).orElseThrow();
        User user = users.findByEmail(userEmail.toLowerCase()).orElseThrow();

        Review r = new Review();
        r.setMovie(movie);
        r.setUser(user);
        r.setRating(req.getRating());
        r.setComment(req.getComment());
        r = reviews.save(r);
        return ReviewResponse.from(r);
    }

    @Override
    public void delete(String requesterEmail, Long reviewId, boolean isAdmin) {
        if (!isAdmin) {
            boolean mine = reviews.existsByIdAndUserEmailIgnoreCase(reviewId, requesterEmail);
            if (!mine) throw new RuntimeException("Only owner or admin can delete");
        }
        reviews.deleteById(reviewId);
    }

    @Override
    public Page<ReviewResponse> list(Long movieId, Pageable pageable) {
        return reviews.findByMovieId(movieId, pageable).map(ReviewResponse::from);
    }

    @Override
    public Double average(Long movieId) {
        return reviews.avgForMovie(movieId);
    }
}
