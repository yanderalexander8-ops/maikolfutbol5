package com.futbol5.futbol5_api.repository;

import com.futbol5.futbol5_api.model.Entrenamiento;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EntrenamientoRepository {

    private static final int MAX_ENTRENAMIENTOS = 3;
    private final List<Entrenamiento> entrenamientos = new ArrayList<>();

    public Entrenamiento guardar(Entrenamiento entrenamiento) {
        if (entrenamientos.size() >= MAX_ENTRENAMIENTOS) {
            throw new IllegalStateException(
                "Ya se registraron los 3 entrenamientos de la semana. " +
                "Reinicia la semana para ingresar nuevos datos."
            );
        }
        entrenamiento.setNumero(entrenamientos.size() + 1);
        entrenamientos.add(entrenamiento);
        return entrenamiento;
    }

    public List<Entrenamiento> findAll() {
        return new ArrayList<>(entrenamientos);
    }

    public int contarEntrenamientos() {
        return entrenamientos.size();
    }

    public boolean semanaCompleta() {
        return entrenamientos.size() == MAX_ENTRENAMIENTOS;
    }

    public void reiniciarSemana() {
        entrenamientos.clear();
    }
}