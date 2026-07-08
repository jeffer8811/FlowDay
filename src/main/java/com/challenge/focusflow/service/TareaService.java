package com.challenge.focusflow.service;

import org.springframework.stereotype.Service;

import com.challenge.focusflow.model.Tarea;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TareaService {

    private final List<Tarea> tareas = new ArrayList<>();
    private Long contador = 1L;

    public void agregar(Tarea tarea) {
        tarea.setId(contador++);
        tareas.add(tarea);
    }

    public List<Tarea> listar() {
        return tareas;
    }

    public void completar(Long id) {
        for (Tarea t : tareas) {
            if (t.getId().equals(id)) {
                t.setCompletada(true);
            }
        }
    }

    public List<Tarea> generarPlan() {

        List<Tarea> copia = new ArrayList<>(tareas);

        copia.sort(new Comparator<Tarea>() {

            @Override
            public int compare(Tarea a, Tarea b) {

                return prioridadValor(a.getPrioridad()) - prioridadValor(b.getPrioridad());

            }

        });

        return copia;

    }

    private int prioridadValor(String prioridad) {

        if (prioridad.equalsIgnoreCase("Alta"))
            return 1;

        if (prioridad.equalsIgnoreCase("Media"))
            return 2;

        return 3;

    }

}