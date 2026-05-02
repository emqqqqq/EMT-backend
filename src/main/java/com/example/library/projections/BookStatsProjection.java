package com.example.library.projections;

public interface BookStatsProjection {
    String getCategory();
    Long getTotalBooks();
    Long getTotalAvailableCopies();
    Long getBooksNotGood();
}