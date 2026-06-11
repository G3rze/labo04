package com.server.app.controllers.cinema;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.server.app.dto.cinema.HallDto;
import com.server.app.dto.response.Pagination;
import com.server.app.dto.response.PaginationMeta;
import com.server.app.entities.cinema.Hall;
import com.server.app.services.cinema.HallService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/cine/salas")
@AllArgsConstructor
public class HallController {

    private final HallService hallService;

    @PostMapping
    public ResponseEntity<Hall> create(@Valid @RequestBody HallDto dto) {
        return ResponseEntity.ok(hallService.create(dto));
    }

    @GetMapping
    public ResponseEntity<Pagination<Hall>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Hall> hallPage = hallService.findAll(page, size);
        List<Hall> halls = hallPage.getContent();
        PaginationMeta meta = new PaginationMeta(page, size, hallPage.getTotalPages(), hallPage.getTotalElements());
        return ResponseEntity.ok(new Pagination<>(halls, meta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hall> findById(@PathVariable Long id) {
        return ResponseEntity.ok(hallService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hall> update(@PathVariable Long id, @Valid @RequestBody HallDto dto) {
        return ResponseEntity.ok(hallService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hallService.delete(id);
        return ResponseEntity.noContent().build();
    }
}