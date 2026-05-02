package com.example.library.dto;

import com.example.library.model.Category;
import com.example.library.model.State;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookListDTO {

    private Long id;
    private String name;
    private Category category;
    private State state;
    private Integer availableCopies;
}