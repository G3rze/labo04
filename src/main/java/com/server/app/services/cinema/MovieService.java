package com.server.app.services.cinema;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.dto.cinema.MovieDto;
import com.server.app.entities.cinema.Movie;
import com.server.app.exceptions.NotFoundException;
import com.server.app.repositories.cinema.MovieRepository;

@Service
@AllArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    @Transactional
    public Movie create(MovieDto dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setDuration(dto.getDuration());
        movie.setGenre(dto.getGenre());
        return movieRepository.save(movie);
    }

    public Page<Movie> findAll(int page, int size) {
        return movieRepository.findAll(PageRequest.of(page, size));
    }

    public Movie findById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Película no encontrada"));
    }

    @Transactional
    public Movie update(Long id, MovieDto dto) {
        Movie movie = findById(id);
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setDuration(dto.getDuration());
        movie.setGenre(dto.getGenre());
        return movieRepository.save(movie);
    }

    @Transactional
    public void delete(Long id) {
        Movie movie = findById(id);
        movieRepository.delete(movie);
    }
}