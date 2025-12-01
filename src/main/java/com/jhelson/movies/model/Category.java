package com.jhelson.movies.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Column(nullable = false, unique = true)
    private String name;

    public Category() {}                         // requerido por JPA
    public Category(String name) { this.name = name; }

    public Short getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
