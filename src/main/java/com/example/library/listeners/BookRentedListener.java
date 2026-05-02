package com.example.library.listeners;

import com.example.library.events.BookRentedEvent;
import com.example.library.model.ActivityLog;
import com.example.library.repository.ActivityLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BookRentedListener {

    private final ActivityLogRepository logRepository;
    private final Logger logger = LoggerFactory.getLogger(BookRentedListener.class);

    public BookRentedListener(ActivityLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @EventListener
    public void handleBookRented(BookRentedEvent event) {
        logger.info("Book '{}' is rented, available copies: {}",
                event.getBook().getName(),
                event.getBook().getAvailableCopies());

        ActivityLog log = new ActivityLog();
        log.setBookName(event.getBook().getName());
        log.setEventType("RENTED");
        log.setEventTime(LocalDateTime.now());
        logRepository.save(log);

        if (event.getBook().getAvailableCopies() == 0) {
            logger.warn("Book '{}' doesn't have available copies", event.getBook().getName());
        }
    }
}
