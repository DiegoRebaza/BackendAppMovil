package com.mastermartini.cursos_service.repository;

import com.mastermartini.cursos_service.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
    Optional<Receta> findByCursoId(Long cursoId);
}