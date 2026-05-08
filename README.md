# Hito 3 - Estructuras de Datos con Java y Spring Boot

API REST construida con **Spring Boot** que aplica:

- arreglos unidimensionales (calificaciones de estudiantes)
- arreglos bidimensionales (matriz de asientos del aula)
- listas enlazadas simples (estudiantes)
- algoritmos de ordenamiento (Bubble Sort)

## Requisitos

- Java 17 o superior
- Maven 3.6+ (o usar el wrapper `./mvnw`)

## Como ejecutar

Desde la raiz del proyecto:

```bash
mvn spring-boot:run
```

O si tienes el wrapper de Maven:

```bash
./mvnw spring-boot:run
```

Tambien puedes abrir el proyecto en **IntelliJ IDEA** o **VS Code** y ejecutar la clase `InstitutoApplication`.

La API se levanta en: `http://localhost:8080`

## Estructura del proyecto

```
src/main/java/com/instituto/
├── InstitutoApplication.java
├── controller/
│   ├── CalificacionesController.java
│   ├── AulaController.java
│   └── EstudiantesController.java
├── service/
│   ├── CalificacionesService.java
│   ├── AulaService.java
│   └── EstudiantesService.java
├── model/
│   └── Estudiante.java
└── estructuras/
    ├── Nodo.java
    └── ListaEstudiantes.java
```

## Endpoints

### Parte 1: Calificaciones (arreglo unidimensional de 110)

| Endpoint | Descripcion |
|---|---|
| `GET /notas/agregar?valor=90` | Agregar una nota |
| `GET /notas` | Mostrar todas las notas |
| `GET /notas/aprobados` | Mostrar solo aprobados (>= 51) |
| `GET /notas/promedio` | Promedio de las notas |
| `GET /notas/max` | Nota maxima |
| `GET /notas/min` | Nota minima |

Ejemplos:
```
http://localhost:8080/notas/agregar?valor=85
http://localhost:8080/notas/agregar?valor=42
http://localhost:8080/notas/promedio
http://localhost:8080/notas/max
```

### Parte 2: Aula (matriz 5x15)

`0 = ocupado`, `1 = libre`. Inicialmente todos los asientos estan libres.

| Endpoint | Descripcion |
|---|---|
| `GET /aula` | Mostrar la matriz |
| `GET /aula/ocupados` | Cantidad de ocupados |
| `GET /aula/ocupar?fila=1&columna=2` | Ocupar asiento |
| `GET /aula/liberar?fila=1&columna=2` | Liberar asiento |

Ejemplos:
```
http://localhost:8080/aula
http://localhost:8080/aula/ocupar?fila=2&columna=3
http://localhost:8080/aula/liberar?fila=2&columna=3
http://localhost:8080/aula/ocupados
```

### Parte 3: Estudiantes (lista enlazada simple)

| Endpoint | Descripcion |
|---|---|
| `GET /estudiantes/agregar?nombre=Ana&puntaje=95&id=1` | Agregar estudiante |
| `GET /estudiantes` | Mostrar todos |
| `GET /estudiantes/ordenados` | Aprobados ordenados de mayor a menor (Bubble Sort) |
| `GET /estudiantes/buscar/Ana` | Buscar por nombre |

Ejemplos:
```
http://localhost:8080/estudiantes/agregar?nombre=Ana&puntaje=95&id=1
http://localhost:8080/estudiantes/agregar?nombre=Juan&puntaje=40&id=2
http://localhost:8080/estudiantes/agregar?nombre=Lucia&puntaje=72&id=3
http://localhost:8080/estudiantes/ordenados
http://localhost:8080/estudiantes/buscar/Ana
```

## Notas tecnicas

- El arreglo de calificaciones es de tamano fijo `110` segun el enunciado.
- La matriz del aula es `5 x 15` segun el enunciado.
- La lista enlazada esta implementada manualmente con clases `Nodo` y `ListaEstudiantes` (no se usa `LinkedList` de Java).
- El ordenamiento es **Bubble Sort** implementado manualmente.
- La nota minima de aprobacion considerada es `51`.
