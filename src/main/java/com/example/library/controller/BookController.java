package com.example.library.controller;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BookListDTO;
import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.model.State;
import com.example.library.projections.BookDetailsProjection;
import com.example.library.projections.BookShortProjection;
import com.example.library.projections.BookStatsProjection;
import com.example.library.projections.BookSummaryProjection;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Book add(@Valid @RequestBody BookDTO dto) {
        return bookService.addBook(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @Valid @RequestBody BookDTO dto) {
        return bookService.updateBook(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (bookService.deleteBook(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{id}/rent")
    public ResponseEntity<Book> rent(@PathVariable Long id) {
        try {
            Optional<Book> rented = bookService.rentBook(id);
            return rented.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/by-category")
    public List<Book> getBooksByCategory(@RequestParam Category category) {
        return bookService.filterByCategory(category);
    }


    //filtriranje po opcionalni parametri, selektiranje na strana i golemina, sorting na knigite
    @GetMapping("/list")
    public Page<BookListDTO> getBooks(
            @RequestParam int page,
            @RequestParam int size,

            @RequestParam(required = false) Category category,
            @RequestParam(required = false) State state,
            @RequestParam(required = false) Long authorId,
            @RequestParam(required = false) Boolean available,

            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equals("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        return bookService.findFiltered(
                category,
                state,
                authorId,
                available,
                PageRequest.of(page, size, sort)
        );
    }

    //kratok prikaz na knigite so projection
    @GetMapping("/short-view")
    public Page<BookShortProjection> getShort(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equals("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();
        return bookService.getBooksShort(PageRequest.of(page, size, sort));
    }

    //detalen prikaz na knigite so projection
    @GetMapping("/detailed-view")
    public Page<BookDetailsProjection> getDetailed(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equals("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();
        return bookService.getBooksDetailed(PageRequest.of(page, size, sort));
    }

    //site knigi so avtor i drzava
    @GetMapping("/graph/all")
    public List<Book> findAllWithAuthorAndCountry() {
        return bookService.findAllWithAuthorAndCountry();
    }

    //summary na knigite preku view
    @GetMapping("/summary")
    public List<BookSummaryProjection> getBookSummary() {
        return bookService.getAllBooksSummary();
    }

    //stats na knigite preku materialized view(skladiran)
    @GetMapping("/stats")
    public List<BookStatsProjection> getBookStats() {
        return bookService.getBookStats();
    }
}