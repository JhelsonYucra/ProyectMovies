package com.jhelson.movies.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name = "reviews",
        uniqueConstraints = @UniqueConstraint(name="ux_review_movie_user",
                columnNames = {"movie_id","user_id"}))
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(optional = false) @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false) private Integer rating; // 1..5
    @Column(columnDefinition = "text") private String comment;
    @Column(nullable = false) private Instant createdAt = Instant.now();


    public Long getId() { return id; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
