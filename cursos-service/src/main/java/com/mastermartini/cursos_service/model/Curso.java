package com.mastermartini.cursos_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cursos")
@Getter
@Setter
@NoArgsConstructor
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(length = 1000)
    private String descripcion;

    private String duracion;
    private String categoria;

    @Enumerated(EnumType.STRING)
    private EstadoCurso estado = EstadoCurso.PENDIENTE;

    private String videoUrl;     // URL o ID de YouTube
    private String autorEmail;
}