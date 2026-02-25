package com.meetingplanner.service;

import com.meetingplanner.model.Reunion;
import com.meetingplanner.model.Sala;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ReunionService {

    private final List<Reunion> reuniones = new ArrayList<>();
    private long idCounter = 1L;

    private final SalaService salaService;

    public ReunionService(SalaService salaService) {
        this.salaService = salaService;
    }

    public List<Reunion> listar() {
        reuniones.sort(Comparator.comparing(Reunion::getId));
        return reuniones;
    }

    public Reunion buscarPorId(Long id) {
        return reuniones.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    public void guardar(Reunion reunion) {
        if (reunion.getId() == null) {
            reunion.setId(idCounter++);
            reuniones.add(reunion);
            return;
        }
        eliminar(reunion.getId());
        reuniones.add(reunion);
    }

    public void eliminar(Long id) {
        reuniones.removeIf(r -> r.getId().equals(id));
    }

    public String nombreSala(Long salaId) {
        Sala sala = salaService.buscarPorId(salaId);
        return sala != null ? sala.getNombre() : "(Sin sala)";
    }

    public boolean salaExiste(Long salaId) {
        return salaService.existe(salaId);
    }
}
