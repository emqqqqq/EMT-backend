package com.example.library.controller;

import com.example.library.model.BookHistory;
import com.example.library.repository.BookHistoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book-history")
public class BookHistoryController {

    private final BookHistoryRepository repository;

    public BookHistoryController(BookHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{bookId}")
    public List<BookHistory> getHistory(@PathVariable Long bookId) {
        return repository.findByBookId(bookId);
    }
}