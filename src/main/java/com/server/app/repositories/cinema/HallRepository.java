package com.server.app.repositories.cinema;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.server.app.entities.cinema.Hall;

@Repository
public interface HallRepository extends JpaRepository<Hall, Long> {
}