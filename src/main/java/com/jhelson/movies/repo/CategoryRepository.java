package com.jhelson.movies.repo;

import com.jhelson.movies.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;



public interface CategoryRepository extends JpaRepository<Category, Short> {
    Optional<Category> findByNameIgnoreCase(String name);
    }