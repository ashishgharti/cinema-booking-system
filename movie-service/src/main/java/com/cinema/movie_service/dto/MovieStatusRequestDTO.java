package com.cinema.movie_service.dto;

import com.cinema.movie_service.model.MovieStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovieStatusRequestDTO {
    @NotNull(message = "Status is required")
    private MovieStatus status;
}
