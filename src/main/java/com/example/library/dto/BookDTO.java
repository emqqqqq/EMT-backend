package com.example.library.dto;

import com.example.library.model.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {

    @NotBlank
    private String name;

    @NotNull
    private Category category;

    @NotNull
    private Long authorId;

    @Min(0)
    private Integer availableCopies;
}