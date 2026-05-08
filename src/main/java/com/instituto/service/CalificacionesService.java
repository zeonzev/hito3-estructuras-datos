package com.instituto.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CalificacionesService {

    // Arreglo unidimensional de exactamente 110 calificaciones
    private final double[] calificaciones = new double[110];
    private int cantidad = 0;

    // Agregar una calificación al arreglo
    public String agregar(double valor) {
        if (cantidad >= 110) {
            return "Arreglo lleno: ya hay 110 calificaciones registradas";
        }
        calificaciones[cantidad] = valor;
        cantidad++;
        return "Calificacion agregada: " + valor + " (total registradas: " + cantidad + ")";
    }

    // Mostrar todas las calificaciones registradas
    public double[] obtenerTodas() {
        double[] copia = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            copia[i] = calificaciones[i];
        }
        return copia;
    }

    // Mostrar todas las calificaciones de aprobacion (>= 51)
    public List<Double> obtenerAprobados() {
        List<Double> aprobados = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            if (calificaciones[i] >= 51) {
                aprobados.add(calificaciones[i]);
            }
        }
        return aprobados;
    }

    // Calcular el promedio
    public double calcularPromedio() {
        if (cantidad == 0) return 0;
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += calificaciones[i];
        }
        return suma / cantidad;
    }

    // Obtener nota mayor (maxima)
    public double obtenerMaxima() {
        if (cantidad == 0) return 0;
        double max = calificaciones[0];
        for (int i = 1; i < cantidad; i++) {
            if (calificaciones[i] > max) {
                max = calificaciones[i];
            }
        }
        return max;
    }

    // Obtener nota menor (minima)
    public double obtenerMinima() {
        if (cantidad == 0) return 0;
        double min = calificaciones[0];
        for (int i = 1; i < cantidad; i++) {
            if (calificaciones[i] < min) {
                min = calificaciones[i];
            }
        }
        return min;
    }
}
