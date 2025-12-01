package com.jhelson.movies.api.dto;

public class CategoryResponse {
    private final Short id;
    private final String name;

    public CategoryResponse(Short id, String name) {
        this.id = id; this.name = name;
    }
    public Short getId() { return id; }
    public String getName() { return name; }
}
