package com.example.library.projections;

public interface BookSummaryProjection {
    Long getBookId();
    String getBookName();
    String getCategory();
    String getState();
    Integer getAvailableCopies();
    String getAuthorFullName();
    String getAuthorCountry();
}