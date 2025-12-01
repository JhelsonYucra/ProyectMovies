package com.jhelson.movies.repo;

import com.jhelson.movies.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(
            value = """
            select m.*
            from movies m
            left join categories c on c.id = m.category_id
            where (:name      is null or m.name ILIKE concat('%%', CAST(:name as text), '%%'))
              and (:category  is null or c.name ILIKE CAST(:category as text))
              and (:year      is null or m.release_year = :year)
            order by m.name
            """,
            countQuery = """
            select count(*)
            from movies m
            left join categories c on c.id = m.category_id
            where (:name      is null or m.name ILIKE concat('%%', CAST(:name as text), '%%'))
              and (:category  is null or c.name ILIKE CAST(:category as text))
              and (:year      is null or m.release_year = :year)
            """,
            nativeQuery = true
    )
    Page<Movie> search(@Param("name") String name,
                       @Param("category") String category,
                       @Param("year") Integer year,
                       Pageable pageable);
}
