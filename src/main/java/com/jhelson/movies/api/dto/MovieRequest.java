package com.jhelson.movies.api.dto;

import jakarta.validation.constraints.*;

public class MovieRequest {
    @NotBlank
    private String name;

    private String synopsis;

    @NotNull
    private Integer releaseYear;

    @NotNull
    private Short categoryId;   // <<< Short (no Long)

    public String getName() { return name; }
    public String getSynopsis() { return synopsis; }
    public Integer getReleaseYear() { return releaseYear; }
    public Short getCategoryId() { return categoryId; }

    public void setName(String name) { this.name = name; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }
    public void setCategoryId(Short categoryId) { this.categoryId = categoryId; }
}