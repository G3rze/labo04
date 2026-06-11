package com.server.app.dto.cinema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowtimeDto {
    private Long id;

    @NotNull(message = "El ID de la película es obligatorio")
    private Long movieId;

    @NotNull(message = "El ID de la sala es obligatorio")
    private Long hallId;

    @NotNull(message = "La hora de inicio es obligatoria")
    private LocalDateTime startTime;

    @Min(value = 0, message = "El precio no puede ser negativo")
    private Double price;
}