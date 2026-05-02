package com.example.library.listeners;

import com.example.library.events.BookRentedEvent;
import com.example.library.model.BookHistory;
import com.example.library.repository.BookHistoryRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class BookHistoryListener {

    private final BookHistoryRepository repository;

    public BookHistoryListener(BookHistoryRepository repository) {
        this.repository = repository;
    }

    private void addEvent(Long bookId, String message) {
        BookHistory history = repository.findByBookId(bookId)
                .stream()
                .findFirst()
                .orElse(new BookHistory());

        if (history.getBookId() == null) {
            history.setBookId(bookId);
        }

        history.getEvents().add(message);
        repository.save(history);
    }

    @EventListener
    public void handleBookRented(BookRentedEvent event) {
        addEvent(event.getBook().getId(), "Book rented with id " + event.getBook().getId());
    }

    public void handleBookAdded(Long bookId) {
        addEvent(bookId, "Book added with id " + bookId);
    }

    public void handleBookUpdated(Long bookId) {
        addEvent(bookId, "Book updated with id " + bookId);
    }

    public void handleBookDeleted(Long bookId) {
        addEvent(bookId, "Book deleted with id " + bookId);
    }
}