package com.instituto.controller;

import com.instituto.service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aula")
public class AulaController {

    @Autowired
    private AulaService service;

    // /aula  ->  muestra la matriz completa
    @GetMapping
    public int[][] mostrarMatriz() {
        return service.obtenerMatriz();
    }

    // /aula/ocupados  ->  cuantos estan ocupados
    @GetMapping("/ocupados")
    public int ocupados() {
        return service.contarOcupados();
    }

    // /aula/ocupar?fila=2&columna=3
    @GetMapping("/ocupar")
    public String ocupar(@RequestParam int fila, @RequestParam int columna) {
        return service.ocupar(fila, columna);
    }

    // /aula/liberar?fila=2&columna=3
    @GetMapping("/liberar")
    public String liberar(@RequestParam int fila, @RequestParam int columna) {
        return service.liberar(fila, columna);
    }
}
