package com.jhelson.movies.api.dto;
import com.jhelson.movies.model.Movie;

public class MovieResponse {
    private Long id;
    private String name;
    private String synopsis;
    private Integer releaseYear;
    private String category;
    private String createdBy;

    public MovieResponse(Long id, String name, String synopsis,
                         Integer releaseYear, String category, String createdBy) {
        this.id = id; this.name = name; this.synopsis = synopsis;
        this.releaseYear = releaseYear; this.category = category; this.createdBy = createdBy;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSynopsis() { return synopsis; }
    public Integer getReleaseYear() { return releaseYear; }
    public String getCategory() { return category; }
    public String getCreatedBy() { return createdBy; }

    public static MovieResponse from(Movie m) {
        return new MovieResponse(
                m.getId(),
                m.getName(),
                m.getSynopsis(),
                m.getReleaseYear(),
                m.getCategory() != null ? m.getCategory().getName() : null,
                m.getCreatedBy() != null ? m.getCreatedBy().getEmail() : null
        );
    }
}
