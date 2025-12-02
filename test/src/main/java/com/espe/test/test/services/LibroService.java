package com.espe.test.test.services;

import java.util.List;
import java.util.Optional;

import com.espe.test.test.modelsentities.Libro;

public interface LibroService {

    List<Libro> buscarTodos();

    Optional<Libro> buscarPorId(Long id);

    Libro crear(Libro libro);            // NUEVO

    Optional<Libro> actualizar(Long id, Libro libro);   // NUEVO

    void eliminarPorId(Long id);
}