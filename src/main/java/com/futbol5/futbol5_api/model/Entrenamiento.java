package com.futbol5.futbol5_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Entrenamiento {

    private int numero;
    private LocalDateTime fechaRegistro;
    private List<JugadorMetricas> jugadores;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JugadorMetricas {

        private String nombre;
        private double potenciaTiro;   
        private double velocidad;      
        private int pasesEfectivos;   
        private double resultado;      
    }
}