package com.mastermartini.cursos_service.dto;

import com.mastermartini.cursos_service.model.EstadoCurso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class Dtos {

    public record CursoRequest(
            @NotBlank String titulo,
            @NotBlank String descripcion,
            String duracion,
            @NotBlank String categoria,
            @NotBlank String videoUrl,
            @NotBlank String autorEmail) {}

    public record EstadoRequest(@NotNull EstadoCurso estado) {}

    public record RecetaRequest(
            @NotBlank String titulo,
            @NotEmpty List<String> ingredientes,
            @NotEmpty List<String> pasos) {}
}