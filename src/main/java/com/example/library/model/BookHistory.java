package com.example.library.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "book_history")
public class BookHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookId;

    @ElementCollection
    @CollectionTable(name = "book_history_events", joinColumns = @JoinColumn(name = "book_history_id"))
    @Column(name = "event")
    private List<String> events = new ArrayList<>();

    private LocalDateTime createdAt = LocalDateTime.now();
}