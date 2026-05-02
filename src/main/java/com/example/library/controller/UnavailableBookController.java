package com.example.library.controller;

import com.example.library.model.UnavailableBookLog;
import com.example.library.repository.UnavailableBookLogRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UnavailableBookController {

    private final UnavailableBookLogRepository logRepository;

    public UnavailableBookController(UnavailableBookLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @GetMapping("/api/unavailable-books")
    public List<UnavailableBookLog> getUnavailableBooks() {
        return logRepository.findAll();
    }
}
