package com.instituto.service;

import com.instituto.estructuras.ListaEstudiantes;
import com.instituto.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudiantesService {

    private final ListaEstudiantes lista = new ListaEstudiantes();

    public String agregar(String nombre, double puntaje, int id) {
        Estudiante e = new Estudiante(nombre, puntaje, id);
        lista.insertar(e);
        return "Estudiante agregado: " + nombre + " (id=" + id + ", puntaje=" + puntaje + ")";
    }

    public List<Estudiante> mostrar() {
        return lista.mostrar();
    }

    public List<Estudiante> ordenarAprobados() {
        return lista.ordenarAprobadosPorPuntaje();
    }

    public Estudiante buscar(String nombre) {
        return lista.buscarPorNombre(nombre);
    }
}
