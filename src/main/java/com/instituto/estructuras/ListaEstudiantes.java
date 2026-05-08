package com.instituto.estructuras;

import com.instituto.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class ListaEstudiantes {

    private Nodo cabeza;

    public ListaEstudiantes() {
        this.cabeza = null;
    }

    // Insertar un estudiante al final de la lista enlazada
    public void insertar(Estudiante estudiante) {
        Nodo nuevo = new Nodo(estudiante);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    // Recorrer la lista enlazada y devolver todos los estudiantes
    public List<Estudiante> mostrar() {
        List<Estudiante> resultado = new ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            resultado.add(actual.estudiante);
            actual = actual.siguiente;
        }
        return resultado;
    }

    // Ordenar SOLO los aprobados (puntaje >= 51) de mayor a menor por puntaje
    // Algoritmo: Bubble Sort
    public List<Estudiante> ordenarAprobadosPorPuntaje() {
        // 1) Pasamos los aprobados a un arreglo
        List<Estudiante> aprobados = new ArrayList<>();
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.estudiante.getPuntaje() >= 51) {
                aprobados.add(actual.estudiante);
            }
            actual = actual.siguiente;
        }

        // 2) Bubble sort de mayor a menor
        int n = aprobados.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (aprobados.get(j).getPuntaje() < aprobados.get(j + 1).getPuntaje()) {
                    Estudiante temp = aprobados.get(j);
                    aprobados.set(j, aprobados.get(j + 1));
                    aprobados.set(j + 1, temp);
                }
            }
        }
        return aprobados;
    }

    // Buscar estudiante por nombre (recorre la lista enlazada)
    public Estudiante buscarPorNombre(String nombre) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.estudiante.getNombre().equalsIgnoreCase(nombre)) {
                return actual.estudiante;
            }
            actual = actual.siguiente;
        }
        return null;
    }
}
