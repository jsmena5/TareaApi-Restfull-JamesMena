package com.espe.test.test.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.espe.test.test.modelsentities.Libro;
import com.espe.test.test.repositories.LibroInterface;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroInterface libroRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarTodos() {
        return (List<Libro>) libroRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libro> buscarPorId(Long id) {
        return libroRepo.findById(id);
    }

    @Override
    @Transactional
    public Libro crear(Libro libro) {
        return libroRepo.save(libro);
    }

    @Override
    @Transactional
    public Optional<Libro> actualizar(Long id, Libro libro) {
        return libroRepo.findById(id).map(existente -> {
            existente.setTitulo(libro.getTitulo());
            existente.setAutor(libro.getAutor());
            existente.setGenero(libro.getGenero());
            return libroRepo.save(existente);
        });
    }

    @Override
    @Transactional
    public void eliminarPorId(Long id) {
        libroRepo.deleteById(id);
    }
}
