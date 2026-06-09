package com.futbol5.futbol5_api.service;

import com.futbol5.futbol5_api.dto.EntrenamientoRequestDTO;
import com.futbol5.futbol5_api.dto.EntrenamientoResponseDTO;
import com.futbol5.futbol5_api.dto.EquipoTitularDTO;
import com.futbol5.futbol5_api.model.Entrenamiento;
import com.futbol5.futbol5_api.repository.EntrenamientoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EntrenamientoService {

    private static final int TITULARES_REQUERIDOS = 5;
    private static final int ENTRENAMIENTOS_REQUERIDOS = 3;

    private static final double PESO_POTENCIA_TIRO = 0.20;
    private static final double PESO_VELOCIDAD    = 0.30;
    private static final double PESO_PASES        = 0.50;

    private final EntrenamientoRepository entrenamientoRepository;

    public EntrenamientoResponseDTO registrarEntrenamiento(EntrenamientoRequestDTO requestDTO) {
        log.info("Registrando entrenamiento #{}", entrenamientoRepository.contarEntrenamientos() + 1);

        List<Entrenamiento.JugadorMetricas> jugadoresConPuntaje = requestDTO.getJugadores()
                .stream()
                .map(this::calcularMetricas)
                .collect(Collectors.toList());

        Entrenamiento entrenamiento = Entrenamiento.builder()
                .fechaRegistro(LocalDateTime.now())
                .jugadores(jugadoresConPuntaje)
                .build();

        entrenamientoRepository.guardar(entrenamiento);

        int registrados = entrenamientoRepository.contarEntrenamientos();
        int faltantes = ENTRENAMIENTOS_REQUERIDOS - registrados;

        return EntrenamientoResponseDTO.builder()
                .mensaje(faltantes == 0
                        ? "Todos los entrenamientos completados. Ya puede consultar el equipo titular."
                        : String.format("Entrenamiento #%d registrado. Faltan %d entrenamiento(s).", registrados, faltantes))
                .entrenamientosRegistrados(registrados)
                .entrenamientosFaltantes(faltantes)
                .build();
    }

    public EquipoTitularDTO obtenerEquipoTitular() {
        if (!entrenamientoRepository.semanaCompleta()) {
            int registrados = entrenamientoRepository.contarEntrenamientos();
            int faltantes = ENTRENAMIENTOS_REQUERIDOS - registrados;

            return EquipoTitularDTO.builder()
                    .mensaje(String.format(
                            "No hay suficiente información. Se requieren %d entrenamientos, " +
                            "solo se han registrado %d. Faltan %d.",
                            ENTRENAMIENTOS_REQUERIDOS, registrados, faltantes))
                    .titulares(Collections.emptyList())
                    .build();
        }

        Map<String, List<Double>> puntajesPorJugador = acumularPuntajes();
        List<EquipoTitularDTO.JugadorTitularDTO> titulares = seleccionarTitulares(puntajesPorJugador);

        return EquipoTitularDTO.builder()
                .mensaje("Equipo titular seleccionado correctamente.")
                .titulares(titulares)
                .build();
    }

    public void reiniciarSemana() {
        entrenamientoRepository.reiniciarSemana();
        log.info("Semana reiniciada.");
    }

    private Entrenamiento.JugadorMetricas calcularMetricas(EntrenamientoRequestDTO.JugadorMetricasDTO dto) {
        double resultado = (dto.getPotenciaTiro() * PESO_POTENCIA_TIRO)
                         + (dto.getVelocidad()    * PESO_VELOCIDAD)
                         + (dto.getPasesEfectivos() * PESO_PASES);

        resultado = Math.round(resultado * 100.0) / 100.0;

        return Entrenamiento.JugadorMetricas.builder()
                .nombre(dto.getNombre())
                .potenciaTiro(dto.getPotenciaTiro())
                .velocidad(dto.getVelocidad())
                .pasesEfectivos(dto.getPasesEfectivos())
                .resultado(resultado)
                .build();
    }

    private Map<String, List<Double>> acumularPuntajes() {
        Map<String, List<Double>> puntajes = new HashMap<>();

        for (Entrenamiento entrenamiento : entrenamientoRepository.findAll()) {
            for (Entrenamiento.JugadorMetricas jugador : entrenamiento.getJugadores()) {
                puntajes.computeIfAbsent(jugador.getNombre(), k -> new ArrayList<>())
                        .add(jugador.getResultado());
            }
        }
        return puntajes;
    }

    private List<EquipoTitularDTO.JugadorTitularDTO> seleccionarTitulares(
            Map<String, List<Double>> puntajesPorJugador) {

        List<Map.Entry<String, Double>> promedios = puntajesPorJugador.entrySet().stream()
                .map(entry -> {
                    double promedio = entry.getValue().stream()
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0.0);
                    promedio = Math.round(promedio * 100.0) / 100.0;
                    return Map.entry(entry.getKey(), promedio);
                })
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(TITULARES_REQUERIDOS)
                .collect(Collectors.toList());

        List<EquipoTitularDTO.JugadorTitularDTO> titulares = new ArrayList<>();
        for (int i = 0; i < promedios.size(); i++) {
            titulares.add(EquipoTitularDTO.JugadorTitularDTO.builder()
                    .posicion(i + 1)
                    .nombre(promedios.get(i).getKey())
                    .puntajePromedio(promedios.get(i).getValue())
                    .build());
        }
        return titulares;
    }
}