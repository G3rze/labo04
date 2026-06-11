package com.server.app.repositories.cinema;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.server.app.entities.cinema.Showtime;

@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    Page<Showtime> findAll(Pageable pageable);
}