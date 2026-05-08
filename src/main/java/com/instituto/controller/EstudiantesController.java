package com.instituto.controller;

import com.instituto.model.Estudiante;
import com.instituto.service.EstudiantesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudiantesController {

    @Autowired
    private EstudiantesService service;

    // /estudiantes/agregar?nombre=Ana&puntaje=95&id=1
    @GetMapping("/agregar")
    public String agregar(@RequestParam String nombre,
                          @RequestParam double puntaje,
                          @RequestParam int id) {
        return service.agregar(nombre, puntaje, id);
    }

    // /estudiantes  ->  todos los estudiantes
    @GetMapping
    public List<Estudiante> mostrar() {
        return service.mostrar();
    }

    // /estudiantes/ordenados  ->  aprobados ordenados de mayor a menor puntaje
    @GetMapping("/ordenados")
    public List<Estudiante> ordenados() {
        return service.ordenarAprobados();
    }

    // /estudiantes/buscar/Juan
    @GetMapping("/buscar/{nombre}")
    public Object buscar(@PathVariable String nombre) {
        Estudiante e = service.buscar(nombre);
        if (e == null) {
            return "Estudiante con nombre '" + nombre + "' no encontrado";
        }
        return e;
    }
}
