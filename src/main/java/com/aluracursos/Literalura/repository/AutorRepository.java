package com.aluracursos.Literalura.repository;

import com.aluracursos.Literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento <= :fecha AND a.fechaFallecimiento >= :fecha")
    List<Autor> listarAutoresVivosEnFecha(Integer fecha);

}
