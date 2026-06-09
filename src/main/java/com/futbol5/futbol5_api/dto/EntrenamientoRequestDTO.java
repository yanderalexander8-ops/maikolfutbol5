package com.futbol5.futbol5_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EntrenamientoRequestDTO {

    @NotNull(message = "La lista de jugadores no puede ser nula")
    @Valid
    private List<JugadorMetricasDTO> jugadores;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JugadorMetricasDTO {

        @NotBlank(message = "El nombre del jugador es obligatorio")
        private String nombre;

        @NotNull(message = "La potencia de tiro es obligatoria")
        @Positive(message = "La potencia de tiro debe ser un valor positivo")
        private Double potenciaTiro;

        @NotNull(message = "La velocidad es obligatoria")
        @Positive(message = "La velocidad debe ser un valor positivo")
        private Double velocidad;

        @NotNull(message = "Los pases efectivos son obligatorios")
        @Min(value = 0, message = "Los pases efectivos no pueden ser negativos")
        private Integer pasesEfectivos;
    }
}