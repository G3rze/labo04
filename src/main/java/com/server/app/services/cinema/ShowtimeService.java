package com.server.app.services.cinema;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.dto.cinema.ShowtimeDto;
import com.server.app.entities.cinema.Showtime;
import com.server.app.exceptions.NotFoundException;
import com.server.app.repositories.cinema.ShowtimeRepository;

@Service
@AllArgsConstructor
public class ShowtimeService {

    private final ShowtimeRepository showtimeRepository;
    private final MovieService movieService;
    private final HallService hallService;

    @Transactional
    public Showtime create(ShowtimeDto dto) {
        Showtime showtime = new Showtime();
        showtime.setMovie(movieService.findById(dto.getMovieId()));
        showtime.setHall(hallService.findById(dto.getHallId()));
        showtime.setStartTime(dto.getStartTime());
        showtime.setPrice(dto.getPrice());
        return showtimeRepository.save(showtime);
    }

    public Page<Showtime> findAll(int page, int size) {
        return showtimeRepository.findAll(PageRequest.of(page, size));
    }

    public Showtime findById(Long id) {
        return showtimeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Función no encontrada"));
    }

    @Transactional
    public Showtime update(Long id, ShowtimeDto dto) {
        Showtime showtime = findById(id);
        showtime.setMovie(movieService.findById(dto.getMovieId()));
        showtime.setHall(hallService.findById(dto.getHallId()));
        showtime.setStartTime(dto.getStartTime());
        showtime.setPrice(dto.getPrice());
        return showtimeRepository.save(showtime);
    }

    @Transactional
    public void delete(Long id) {
        Showtime showtime = findById(id);
        showtimeRepository.delete(showtime);
    }
}