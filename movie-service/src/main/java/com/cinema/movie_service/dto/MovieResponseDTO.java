package com.cinema.movie_service.dto;

import com.cinema.movie_service.model.MovieStatus;
import java.time.LocalDate;

public record MovieResponseDTO(
         Long id,
         String title,
         String description,
         Integer durationMinutes,
         String genre,
         String language,
         LocalDate releaseDate,
         MovieStatus status){
}
