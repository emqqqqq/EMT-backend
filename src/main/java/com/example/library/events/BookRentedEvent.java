package com.example.library.events;

import com.example.library.model.Book;
import org.springframework.context.ApplicationEvent;

public class BookRentedEvent extends ApplicationEvent {

    private final Book book;

    public BookRentedEvent(Object source, Book book) {
        super(source);
        this.book = book;
    }

    public Book getBook() {
        return book;
    }
}