package com.example.library.projections;

import com.example.library.model.Category;
import com.example.library.model.State;

public interface BookDetailsProjection {
    Long getId();
    String getName();
    Category getCategory();
    State getState();
    Integer getAvailableCopies();
    String getAuthorFirstName();
    String getAuthorLastName();
    String getAuthorCountry();
}