package com.futbol5.futbol5_api.controller;

import com.futbol5.futbol5_api.dto.EntrenamientoRequestDTO;
import com.futbol5.futbol5_api.dto.EntrenamientoResponseDTO;
import com.futbol5.futbol5_api.dto.EquipoTitularDTO;
import com.futbol5.futbol5_api.service.EntrenamientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    @PostMapping("/entrenamientos")
    public ResponseEntity<EntrenamientoResponseDTO> registrarEntrenamiento(
            @Valid @RequestBody EntrenamientoRequestDTO requestDTO) {

        log.info("Petición recibida: POST /api/entrenamientos");
        EntrenamientoResponseDTO response = entrenamientoService.registrarEntrenamiento(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/equipo-titular")
    public ResponseEntity<EquipoTitularDTO> obtenerEquipoTitular() {

        log.info("Petición recibida: GET /api/equipo-titular");
        EquipoTitularDTO response = entrenamientoService.obtenerEquipoTitular();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/entrenamientos")
    public ResponseEntity<Void> reiniciarSemana() {

        log.info("Petición recibida: DELETE /api/entrenamientos");
        entrenamientoService.reiniciarSemana();
        return ResponseEntity.noContent().build();
    }
}