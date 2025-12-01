package com.jhelson.movies.repo;

import com.jhelson.movies.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<Review> findByMovieId(Long movieId, Pageable pageable);

    @Query("select avg(r.rating) from Review r where r.movie.id = :movieId")
    Double avgForMovie(Long movieId);

    boolean existsByIdAndUserEmailIgnoreCase(Long id, String email);
}
