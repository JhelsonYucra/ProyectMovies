package com.jhelson.movies.service;

import com.jhelson.movies.api.dto.MovieRequest;
import com.jhelson.movies.api.dto.MovieResponse;
import org.springframework.data.domain.*;

public interface MovieService {
    MovieResponse create(String creatorEmail, MovieRequest req);
    MovieResponse update(Long id, MovieRequest req);
    void delete(Long id);
    Page<MovieResponse> search(String name, String category, Integer year, Pageable pageable);
    MovieResponse getById(Long id);
}
