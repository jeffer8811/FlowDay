package com.challenge.focusflow.model;

public class Tarea {

    private Long id;
    private String nombre;
    private String prioridad;
    private int duracion;
    private String energia;
    private boolean completada;

    public Tarea() {
    }

    public Tarea(Long id, String nombre, String prioridad, int duracion, String energia) {
        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.duracion = duracion;
        this.energia = energia;
        this.completada = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getEnergia() {
        return energia;
    }

    public void setEnergia(String energia) {
        this.energia = energia;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}