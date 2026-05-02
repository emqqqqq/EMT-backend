package com.example.library.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class BookStatsService{
    private final JdbcTemplate jdbcTemplate;
    private final Logger logger = LoggerFactory.getLogger(BookStatsService.class);

    public BookStatsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Scheduled(fixedRateString = "${materialized.view.refresh.rate:60000}")
    public void refreshMaterializedView() {
        logger.info("REFRESH STARTED");
        jdbcTemplate.execute("REFRESH MATERIALIZED VIEW book_stats_mv");
        logger.info("COMPLETED REFRESH");
    }
}
