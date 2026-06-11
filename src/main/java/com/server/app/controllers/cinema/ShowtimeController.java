package com.server.app.controllers.cinema;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.server.app.dto.cinema.ShowtimeDto;
import com.server.app.dto.response.Pagination;
import com.server.app.dto.response.PaginationMeta;
import com.server.app.entities.cinema.Showtime;
import com.server.app.services.cinema.ShowtimeService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/cine/catalogo")
@AllArgsConstructor
public class ShowtimeController {

    private final ShowtimeService showtimeService;

    @PostMapping
    public ResponseEntity<Showtime> create(@Valid @RequestBody ShowtimeDto dto) {
        return ResponseEntity.ok(showtimeService.create(dto));
    }

    @GetMapping
    public ResponseEntity<Pagination<Showtime>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Showtime> showtimePage = showtimeService.findAll(page, size);
        List<Showtime> showtimes = showtimePage.getContent();
        PaginationMeta meta = new PaginationMeta(page, size, showtimePage.getTotalPages(), showtimePage.getTotalElements());
        return ResponseEntity.ok(new Pagination<>(showtimes, meta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Showtime> findById(@PathVariable Long id) {
        return ResponseEntity.ok(showtimeService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Showtime> update(@PathVariable Long id, @Valid @RequestBody ShowtimeDto dto) {
        return ResponseEntity.ok(showtimeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        showtimeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}