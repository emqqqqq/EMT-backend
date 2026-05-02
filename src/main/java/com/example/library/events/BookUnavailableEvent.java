package com.example.library.events;

import com.example.library.model.Book;
import org.springframework.context.ApplicationEvent;

public class BookUnavailableEvent extends ApplicationEvent {

    private final Book book;

    public BookUnavailableEvent(Object source, Book book) {
        super(source);
        this.book = book;
    }

    public Book getBook() {
        return book;
    }
}
