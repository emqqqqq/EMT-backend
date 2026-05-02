package com.example.library.repository;

import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.model.State;
import com.example.library.projections.BookDetailsProjection;
import com.example.library.projections.BookShortProjection;
import com.example.library.projections.BookStatsProjection;
import com.example.library.projections.BookSummaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByDeletedFalse();
    Optional<Book> findByIdAndDeletedFalse(Long id);

    List<Book> findByCategoryAndDeletedFalse(Category category);

    //filtriranje, pages
    @Query("""
    SELECT b FROM Book b
    WHERE (:category IS NULL OR b.category = :category)
    AND (:state IS NULL OR b.state = :state)
    AND (:authorId IS NULL OR b.author.id = :authorId)
    AND (:available IS NULL OR 
         (:available = true AND b.availableCopies > 0) OR
         (:available = false AND b.availableCopies = 0))
    """)
    Page<Book> findFiltered(
            @Param("category") Category category,
            @Param("state") State state,
            @Param("authorId") Long authorId,
            @Param("available") Boolean available,
            Pageable pageable
    );

    //kratok opis na proekcii
    Page<BookShortProjection> findAllBy(Pageable pageable);

    //detalen opis na proekcii
    @Query("""
        SELECT b.id AS id,
               b.name AS name,
               b.category AS category,
               b.state AS state,
               b.availableCopies AS availableCopies,
               b.author.name AS authorFirstName,
               b.author.surname AS authorLastName,
               b.author.country.name AS authorCountry
        FROM Book b
    """)
    Page<BookDetailsProjection> findAllDetailed(Pageable pageable);

    //so entitygraph vcituvanje na avtor i drzava so sekoja kniga, morase so query inace ke trebase override na standardniot findall metod od crud za knigite
    @EntityGraph(attributePaths = {"author", "author.country"})
    @Query("SELECT b FROM Book b")
    List<Book> findAllWithAuthorAndCountry();

    //summary na knigite preku view
    @Query(value = "SELECT * FROM book_summary_view", nativeQuery = true)
    List<BookSummaryProjection> findAllBooksSummary();

    //stats na knigite preku materialized view(skladiran)
    @Query(value = "SELECT * FROM book_stats_mv", nativeQuery = true)
    List<BookStatsProjection> findAllStats();
}