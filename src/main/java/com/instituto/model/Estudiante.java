package com.instituto.model;

public class Estudiante {

    private String nombre;
    private double puntaje;
    private int id;

    public Estudiante() {}

    public Estudiante(String nombre, double puntaje, int id) {
        this.nombre = nombre;
        this.puntaje = puntaje;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(double puntaje) {
        this.puntaje = puntaje;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
