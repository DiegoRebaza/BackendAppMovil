package com.mastermartini.cursos_service.repository;

import com.mastermartini.cursos_service.model.Curso;
import com.mastermartini.cursos_service.model.EstadoCurso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByEstado(EstadoCurso estado);
}