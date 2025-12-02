package com.espe.test.test.controllers;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.espe.test.test.modelsentities.Libro;
import com.espe.test.test.services.LibroService;

@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // -----------------------------------------
    // LISTAR TODOS
    // -----------------------------------------
    @GetMapping
    public ResponseEntity<List<Libro>> listarLibros() {
        return ResponseEntity.ok(libroService.buscarTodos());
    }

    // -----------------------------------------
    // BUSCAR POR ID
    // -----------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Libro> libro = libroService.buscarPorId(id);
        return libro.isPresent()
                ? ResponseEntity.ok(libro.get())
                : ResponseEntity.notFound().build();
    }

    // -----------------------------------------
    // CREAR LIBRO - 201 CREATED
    // -----------------------------------------
    @PostMapping
    public ResponseEntity<Libro> guardarLibro(@RequestBody Libro libro) {
        Libro libroGuardado = libroService.crear(libro);
        URI location = URI.create("/api/libros/" + libroGuardado.getId());
        return ResponseEntity.created(location).body(libroGuardado);
    }

    // -----------------------------------------
    // ACTUALIZAR LIBRO - 200 OK o 404
    // -----------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarLibro(@PathVariable Long id, @RequestBody Libro libro) {

        Optional<Libro> libroActualizado = libroService.actualizar(id, libro);

        return libroActualizado.isPresent()
                ? ResponseEntity.ok(libroActualizado.get())
                : ResponseEntity.notFound().build();
    }

    // -----------------------------------------
    // ELIMINAR
    // -----------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLibro(@PathVariable Long id) {
        Optional<Libro> libro = libroService.buscarPorId(id);

        if (!libro.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        libroService.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}