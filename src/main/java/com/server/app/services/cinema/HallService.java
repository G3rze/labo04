package com.server.app.services.cinema;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.server.app.dto.cinema.HallDto;
import com.server.app.entities.cinema.Hall;
import com.server.app.exceptions.NotFoundException;
import com.server.app.repositories.cinema.HallRepository;

@Service
@AllArgsConstructor
public class HallService {

    private final HallRepository hallRepository;

    @Transactional
    public Hall create(HallDto dto) {
        Hall hall = new Hall();
        hall.setName(dto.getName());
        hall.setCapacity(dto.getCapacity());
        return hallRepository.save(hall);
    }

    public Page<Hall> findAll(int page, int size) {
        return hallRepository.findAll(PageRequest.of(page, size));
    }

    public Hall findById(Long id) {
        return hallRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sala no encontrada"));
    }

    @Transactional
    public Hall update(Long id, HallDto dto) {
        Hall hall = findById(id);
        hall.setName(dto.getName());
        hall.setCapacity(dto.getCapacity());
        return hallRepository.save(hall);
    }

    @Transactional
    public void delete(Long id) {
        Hall hall = findById(id);
        hallRepository.delete(hall);
    }
}