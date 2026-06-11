package com.server.app.dto.cinema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MovieDto {
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255, message = "El título no puede superar 255 caracteres")
    private String title;

    private String description;

    @Min(value = 1, message = "La duración debe ser al menos 1 minuto")
    private Integer duration;

    @NotBlank(message = "El género es obligatorio")
    private String genre;
}