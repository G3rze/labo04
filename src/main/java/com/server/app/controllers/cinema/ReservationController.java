package com.server.app.controllers.cinema;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.server.app.dto.cinema.ReservationDto;
import com.server.app.dto.response.Pagination;
import com.server.app.dto.response.PaginationMeta;
import com.server.app.entities.User;
import com.server.app.entities.cinema.Reservation;
import com.server.app.services.cinema.ReservationService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/cine/reservas")
@AllArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> create(
            @Valid @RequestBody ReservationDto dto,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(reservationService.create(dto, user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @GetMapping
    public ResponseEntity<Pagination<Reservation>> findMyReservations(
            @AuthenticationPrincipal User user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Reservation> reservationPage = reservationService.findByUserId((long) user.getId(), page, size);
        List<Reservation> reservations = reservationPage.getContent();
        PaginationMeta meta = new PaginationMeta(page, size, reservationPage.getTotalPages(), reservationPage.getTotalElements());
        return ResponseEntity.ok(new Pagination<>(reservations, meta));
    }
}