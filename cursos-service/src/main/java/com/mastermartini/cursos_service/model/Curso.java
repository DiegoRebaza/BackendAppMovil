package com.mastermartini.cursos_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

    // YOUTUBE: URL o ID de YouTube.
    // ARCHIVO: ruta relativa para reproducir, "api/cursos/{id}/video".
    private String videoUrl;
    private String autorEmail;

    @Enumerated(EnumType.STRING)
    private TipoVideo tipoVideo = TipoVideo.YOUTUBE;

    // Nombre del archivo guardado en el servidor. No se expone en la API.
    @JsonIgnore
    private String archivoVideo;
}
