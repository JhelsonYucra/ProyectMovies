package com.jhelson.movies.api;

import com.jhelson.movies.api.dto.*;
import com.jhelson.movies.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class ReviewController {

    private final ReviewService service;
    public ReviewController(ReviewService service) { this.service = service; }

    // GET público: lista reviews de una película
    @GetMapping("/movies/{movieId}/reviews")
    public ResponseBase<Page<ReviewResponse>> list(
            @PathVariable Long movieId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String dir
    ) {
        Sort sort = "DESC".equalsIgnoreCase(dir) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        var data = service.list(movieId, PageRequest.of(page, size, sort));
        return new ResponseBase<>("OK", 0, data);
    }

    // GET público: promedio
    @GetMapping("/movies/{movieId}/rating")
    public ResponseBase<Double> average(@PathVariable Long movieId) {
        return new ResponseBase<>("OK", 0, service.average(movieId));
    }

    // POST autenticado (USER o ADMIN)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping("/movies/{movieId}/reviews")
    public ResponseBase<ReviewResponse> add(
            Authentication auth,
            @PathVariable Long movieId,
            @Valid @RequestBody ReviewRequest req
    ) {
        var created = service.add(auth.getName(), movieId, req);
        return new ResponseBase<>("Created", 0, created);
    }

    // DELETE: owner o ADMIN
    @DeleteMapping("/reviews/{id}")
    public ResponseBase<Void> delete(Authentication auth, @PathVariable Long id) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        service.delete(auth.getName(), id, isAdmin);
        return new ResponseBase<>("Deleted", 0, null);
    }
}
