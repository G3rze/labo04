package com.server.app.services.cinema;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.dto.cinema.ReservationDto;
import com.server.app.entities.User;
import com.server.app.entities.cinema.Reservation;
import com.server.app.entities.cinema.Showtime;
import com.server.app.exceptions.NotFoundException;
import com.server.app.repositories.cinema.ReservationRepository;

@Service
@AllArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ShowtimeService showtimeService;

    @Transactional
    public Reservation create(ReservationDto dto, User user) {
        Reservation reservation = new Reservation();
        reservation.setShowtime(showtimeService.findById(dto.getShowtimeId()));
        reservation.setUser(user);
        reservation.setSeats(dto.getSeats());
        return reservationRepository.save(reservation);
    }

    public Page<Reservation> findByUserId(Long userId, int page, int size) {
        return reservationRepository.findByUserId(userId, PageRequest.of(page, size));
    }

    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reserva no encontrada"));
    }
}