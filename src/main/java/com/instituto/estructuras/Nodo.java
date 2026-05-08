package com.instituto.estructuras;

import com.instituto.model.Estudiante;

public class Nodo {

    public Estudiante estudiante;
    public Nodo siguiente;

    public Nodo(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.siguiente = null;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }
}
