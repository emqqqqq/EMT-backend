package com.example.library.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CountryDTO {

    @NotNull(message = "Country name is required")
    @Size(min = 2, max = 50)
    private String name;

    @NotNull(message = "Continent is required")
    @Size(min = 2, max = 50)
    private String continent;
}