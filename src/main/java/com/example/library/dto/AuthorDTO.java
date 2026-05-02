package com.example.library.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AuthorDTO {

    @NotNull(message = "Author name is required")
    @Size(min = 2, max = 50)
    private String name;

    @NotNull(message = "Author surname is required")
    @Size(min = 2, max = 50)
    private String surname;

    @NotNull(message = "Country ID is required")
    private Long countryId;
}