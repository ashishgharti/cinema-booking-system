package com.cinema.movie_service.controller;

import com.cinema.movie_service.dto.MovieRequestDTO;
import com.cinema.movie_service.dto.MovieResponseDTO;
import com.cinema.movie_service.model.MovieStatus;
import com.cinema.movie_service.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService service;

    @PostMapping
    public ResponseEntity<MovieResponseDTO> create(@RequestBody MovieRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public List<MovieResponseDTO> getAll(@RequestParam(required = false) MovieStatus status){
        return service.getAll(status);
    }

    @GetMapping("/{id}")
    public MovieResponseDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public MovieResponseDTO create(@PathVariable Long id, @RequestBody MovieRequestDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
