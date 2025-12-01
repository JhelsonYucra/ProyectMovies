package com.jhelson.movies.config;

import com.jhelson.movies.model.*;
import com.jhelson.movies.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(UserRepository users, CategoryRepository categories,
                               BCryptPasswordEncoder encoder) {
        return args -> {
            // Usuarios
            users.findByEmail("admin@demo.com").orElseGet(() ->
                    users.save(new User("admin@demo.com", encoder.encode("admin123"), Role.ADMIN)));
            users.findByEmail("user@demo.com").orElseGet(() ->
                    users.save(new User("user@demo.com", encoder.encode("user123"), Role.USER)));

            // Categorías base
            List<String> base = List.of("Action", "Drama", "Comedy", "Science Fiction");
            for (String n : base) {
                if (categories.findByNameIgnoreCase(n).isEmpty()) {
                    categories.save(new Category(n));
                }
            }
        };
    }
}
