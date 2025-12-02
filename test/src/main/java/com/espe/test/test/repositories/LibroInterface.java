package com.espe.test.test.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.espe.test.test.modelsentities.Libro;

@Repository
@Transactional
public interface LibroInterface extends CrudRepository<Libro, Long> {

}