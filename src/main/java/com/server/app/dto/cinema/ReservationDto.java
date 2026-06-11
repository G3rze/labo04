package com.server.app.dto.cinema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReservationDto {
    private Long id;

    @NotNull(message = "El ID de la función es obligatorio")
    private Long showtimeId;

    @Min(value = 1, message = "Debe reservar al menos 1 asiento")
    private Integer seats;
}