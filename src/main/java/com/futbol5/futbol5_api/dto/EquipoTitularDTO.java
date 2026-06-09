package com.futbol5.futbol5_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipoTitularDTO {

    private String mensaje;
    private List<JugadorTitularDTO> titulares;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JugadorTitularDTO {

        private String nombre;
        private double puntajePromedio;
        private int posicion;
    }
}