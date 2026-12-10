package com.cinema.movie_service.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MovieRequestDTO {
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    private String title;

    @NotNull(message = "Duration should be given")
    @Min(value = 1,message = "should be more than 1")
    @Max(value = 400, message = "should be less than 400")
    private Integer durationMinutes;

    @NotNull(message = "Release date is required")
    private LocalDate releaseDate;

    @Size(max = 2000, message = "Should not be more than 2000")
    private String description;

    @Size(max = 50, message = "Genre must be at most 50 characters")
    private String genre;

    @Size(max = 50, message = "Language must be at most 50 characters")
    private String language;
}
