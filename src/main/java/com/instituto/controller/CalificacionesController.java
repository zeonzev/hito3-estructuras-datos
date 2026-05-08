package com.instituto.controller;

import com.instituto.service.CalificacionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notas")
public class CalificacionesController {

    @Autowired
    private CalificacionesService service;

    // /notas/agregar?valor=85
    @GetMapping("/agregar")
    public String agregar(@RequestParam double valor) {
        return service.agregar(valor);
    }

    // /notas  ->  todas las calificaciones
    @GetMapping
    public double[] todas() {
        return service.obtenerTodas();
    }

    // /notas/aprobados  ->  solo las que pasaron (>= 51)
    @GetMapping("/aprobados")
    public List<Double> aprobados() {
        return service.obtenerAprobados();
    }

    // /notas/promedio
    @GetMapping("/promedio")
    public double promedio() {
        return service.calcularPromedio();
    }

    // /notas/max
    @GetMapping("/max")
    public double max() {
        return service.obtenerMaxima();
    }

    // /notas/min
    @GetMapping("/min")
    public double min() {
        return service.obtenerMinima();
    }
}
