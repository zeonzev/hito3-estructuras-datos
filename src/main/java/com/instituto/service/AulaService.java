package com.instituto.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class AulaService {

    // Arreglo bidimensional 5 filas x 15 columnas
    // 0 = asiento NO libre (ocupado)
    // 1 = asiento desocupado (libre)
    private final int[][] aula = new int[5][15];

    @PostConstruct
    public void inicializar() {
        // Al iniciar, todos los asientos estan libres (1)
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 15; j++) {
                aula[i][j] = 1;
            }
        }
    }

    // Mostrar la matriz completa
    public int[][] obtenerMatriz() {
        return aula;
    }

    // Ocupar un asiento (lo pone en 0)
    public String ocupar(int fila, int columna) {
        if (fila < 0 || fila >= 5 || columna < 0 || columna >= 15) {
            return "Posicion invalida. Fila: 0-4, Columna: 0-14";
        }
        if (aula[fila][columna] == 0) {
            return "El asiento [" + fila + "][" + columna + "] ya estaba ocupado";
        }
        aula[fila][columna] = 0;
        return "Asiento [" + fila + "][" + columna + "] ocupado correctamente";
    }

    // Liberar un asiento (lo pone en 1)
    public String liberar(int fila, int columna) {
        if (fila < 0 || fila >= 5 || columna < 0 || columna >= 15) {
            return "Posicion invalida. Fila: 0-4, Columna: 0-14";
        }
        if (aula[fila][columna] == 1) {
            return "El asiento [" + fila + "][" + columna + "] ya estaba libre";
        }
        aula[fila][columna] = 1;
        return "Asiento [" + fila + "][" + columna + "] liberado correctamente";
    }

    // Contar cuantos asientos estan ocupados
    public int contarOcupados() {
        int contador = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 15; j++) {
                if (aula[i][j] == 0) {
                    contador++;
                }
            }
        }
        return contador;
    }
}
