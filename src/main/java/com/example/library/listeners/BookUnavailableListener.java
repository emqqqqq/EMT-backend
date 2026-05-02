package com.example.library.listeners;

import com.example.library.events.BookUnavailableEvent;
import com.example.library.model.Book;
import com.example.library.model.UnavailableBookLog;
import com.example.library.repository.UnavailableBookLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class BookUnavailableListener {

    private final UnavailableBookLogRepository logRepository;
    private final Logger logger = LoggerFactory.getLogger(BookUnavailableListener.class);

    public BookUnavailableListener(UnavailableBookLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @EventListener
    public void handleBookUnavailable(BookUnavailableEvent event) {
        Book book = event.getBook();

        logger.warn("Book '{}' is now unavailable!", book.getName());

        UnavailableBookLog log = new UnavailableBookLog();
        log.setBookName(book.getName());
        log.setEventTime(java.time.LocalDateTime.now());
        logRepository.save(log);
    }
}
