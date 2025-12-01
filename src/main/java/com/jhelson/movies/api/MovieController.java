package com.jhelson.movies.api;

import com.jhelson.movies.api.dto.*;
import com.jhelson.movies.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;
    public MovieController(MovieService movieService) { this.movieService = movieService; }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseBase<MovieResponse> create(Authentication auth, @Valid @RequestBody MovieRequest req) {
        var created = movieService.create(auth.getName().toLowerCase(), req);
        return new ResponseBase<>("Created", 0, created);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseBase<MovieResponse> update(@PathVariable Long id, @Valid @RequestBody MovieRequest req) {
        var updated = movieService.update(id, req);
        return new ResponseBase<>("Updated", 0, updated);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseBase<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return new ResponseBase<>("Deleted", 0, null);
    }

    @GetMapping("/{id}")
    public ResponseBase<MovieResponse> getById(@PathVariable Long id) {
        var data = movieService.getById(id);
        return new ResponseBase<>("OK", 0, data);
    }


    @GetMapping
    public ResponseBase<Page<MovieResponse>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer year,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String dir
    ) {
        Sort sort = "DESC".equalsIgnoreCase(dir) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        var result = movieService.search(name, category, year, PageRequest.of(page, size, sort));
        return new ResponseBase<>("OK", 0, result);
    }
}
