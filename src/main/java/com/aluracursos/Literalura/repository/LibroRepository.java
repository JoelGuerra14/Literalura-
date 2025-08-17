package com.aluracursos.Literalura.repository;

import com.aluracursos.Literalura.model.Idioma;
import com.aluracursos.Literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByIdioma(Idioma idioma);
    Optional<Libro> findByTitulo(String titulo);
}
