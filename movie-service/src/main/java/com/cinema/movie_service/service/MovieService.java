package com.cinema.movie_service.service;

import com.cinema.movie_service.dto.MovieRequestDTO;
import com.cinema.movie_service.dto.MovieResponseDTO;
import com.cinema.movie_service.dto.MovieStatusRequestDTO;
import com.cinema.movie_service.exception.InvalidStatusTransitionException;
import com.cinema.movie_service.exception.ResourceNotFoundException;
import com.cinema.movie_service.model.Movie;
import com.cinema.movie_service.model.MovieStatus;
import com.cinema.movie_service.repo.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    @Transactional
    public MovieResponseDTO create(MovieRequestDTO movieRequestDTO){
        Movie movie=new Movie();
        applyRequest(movie,movieRequestDTO);
        return toResponse(movieRepository.save(movie));
    }

    @Transactional(readOnly = true)
    public List<MovieResponseDTO> getAll(MovieStatus status){
        List<Movie> movies=(status==null)
                ? movieRepository.findAll()
                : movieRepository.findByStatus(status);
        return movies.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponseDTO getById(Long id){
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public MovieResponseDTO update(Long id, MovieRequestDTO movieRequestDTO){
        Movie movie=findOrThrow(id);
        applyRequest(movie,movieRequestDTO);
        return toResponse(movieRepository.save(movie));
    }

    @Transactional
    public MovieResponseDTO updateStatus(Long id,MovieStatus newStatus){
        Movie movie=findOrThrow(id);
        if (!movie.getStatus().canTransitionTo(newStatus)){
            throw new InvalidStatusTransitionException("Cannot change status from " + movie.getStatus() + " to " + newStatus);
        }
        movie.setStatus(newStatus);
        return toResponse(movieRepository.save(movie));
    }
    @Transactional
    public void delete(Long id){
        movieRepository.delete(findOrThrow(id));
    }

    private Movie findOrThrow(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie not found with id: " +id));
    }

    private void applyRequest(Movie m,MovieRequestDTO dto){
        m.setTitle(dto.getTitle());
        m.setDescription(dto.getDescription());
        m.setGenre(dto.getGenre());
        m.setLanguage(dto.getLanguage());
        m.setDurationMinutes(dto.getDurationMinutes());
        m.setReleaseDate(dto.getReleaseDate());
    }

    private MovieResponseDTO toResponse(Movie m){
        return new MovieResponseDTO(m.getId(),m.getTitle(),
                m.getDescription(),m.getDurationMinutes(),
                m.getGenre(),m.getLanguage()
                ,m.getReleaseDate(),m.getStatus());
    }
}
