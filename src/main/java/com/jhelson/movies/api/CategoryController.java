package com.jhelson.movies.api;

import com.jhelson.movies.api.dto.*;
import com.jhelson.movies.model.Category;
import com.jhelson.movies.repo.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryRepository categories;
    public CategoryController(CategoryRepository categories) { this.categories = categories; }

    @GetMapping
    public ResponseBase<List<CategoryResponse>> list() {
        var data = categories.findAll().stream()
                .map(c -> new CategoryResponse(c.getId(), c.getName()))
                .toList();
        return new ResponseBase<>("OK", 0, data);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseBase<CategoryResponse> create(@Valid @RequestBody CategoryRequest req) {
        var saved = categories.save(new Category(req.getName()));
        return new ResponseBase<>("Created", 0, new CategoryResponse(saved.getId(), saved.getName()));
    }
}
