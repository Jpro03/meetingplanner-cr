package com.meetingplanner.service;

import com.meetingplanner.model.Sala;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class SalaService {

    private final List<Sala> salas = new ArrayList<>();
    private long idCounter = 1L;

    public SalaService() {
        // Datos de prueba opcionales
        guardar(new Sala(null, "Sala A", 10));
        guardar(new Sala(null, "Sala B", 20));
    }

    public List<Sala> listar() {
        salas.sort(Comparator.comparing(Sala::getId));
        return salas;
    }

    public Sala buscarPorId(Long id) {
        return salas.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

    public void guardar(Sala sala) {
        if (sala.getId() == null) {
            sala.setId(idCounter++);
            salas.add(sala);
            return;
        }
        // update
        eliminar(sala.getId());
        salas.add(sala);
    }

    public void eliminar(Long id) {
        salas.removeIf(s -> s.getId().equals(id));
    }

    public boolean existe(Long id) {
        return buscarPorId(id) != null;
    }
}
