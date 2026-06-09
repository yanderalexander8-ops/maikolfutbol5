package com.futbol5.futbol5_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EntrenamientoResponseDTO {

    private String mensaje;
    private int entrenamientosRegistrados;
    private int entrenamientosFaltantes;
}