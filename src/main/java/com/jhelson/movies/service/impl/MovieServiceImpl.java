package com.jhelson.movies.service.impl;

import com.jhelson.movies.api.dto.MovieRequest;
import com.jhelson.movies.api.dto.MovieResponse;
import com.jhelson.movies.model.Category;
import com.jhelson.movies.model.Movie;
import com.jhelson.movies.model.User;
import com.jhelson.movies.repo.CategoryRepository;
import com.jhelson.movies.repo.MovieRepository;
import com.jhelson.movies.repo.UserRepository;
import com.jhelson.movies.service.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movies;
    private final CategoryRepository categories;
    private final UserRepository users;

    public MovieServiceImpl(MovieRepository movies, CategoryRepository categories, UserRepository users) {
        this.movies = movies;
        this.categories = categories;
        this.users = users;
    }

    @Override
    public MovieResponse create(String creatorEmail, MovieRequest req) {
        var user = users.findByEmail(creatorEmail.toLowerCase()).orElseThrow();
        var cat  = categories.findById(req.getCategoryId()).orElseThrow();

        var m = new Movie();
        m.setName(req.getName());
        m.setSynopsis(req.getSynopsis());
        m.setReleaseYear(req.getReleaseYear());
        m.setCategory(cat);
        m.setCreatedBy(user);

        m = movies.save(m);
        return MovieResponse.from(m);
    }

    @Override
    public MovieResponse update(Long id, MovieRequest req) {
        var cat = categories.findById(req.getCategoryId()).orElseThrow();
        var m   = movies.findById(id).orElseThrow();

        m.setName(req.getName());
        m.setSynopsis(req.getSynopsis());
        m.setReleaseYear(req.getReleaseYear());
        m.setCategory(cat);

        return MovieResponse.from(m);
    }

    @Override
    public void delete(Long id) {
        movies.deleteById(id);
    }

    @Override
    public MovieResponse getById(Long id) {
        var m = movies.findById(id).orElseThrow();
        return MovieResponse.from(m);
    }

    @Override
    public Page<MovieResponse> search(String name, String category, Integer year, Pageable pageable) {
        String nameLower     = (name == null || name.isBlank()) ? null : name.toLowerCase();
        String categoryLower = (category == null || category.isBlank()) ? null : category.toLowerCase();

        return movies.search(nameLower, categoryLower, year, pageable)
                .map(MovieResponse::from);
    }



}
