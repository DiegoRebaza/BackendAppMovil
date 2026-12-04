package com.mastermartini.cursos_service.controller;

import com.mastermartini.cursos_service.dto.Dtos.CursoRequest;
import com.mastermartini.cursos_service.dto.Dtos.EstadoRequest;
import com.mastermartini.cursos_service.dto.Dtos.RecetaRequest;
import com.mastermartini.cursos_service.exception.ApiException;
import com.mastermartini.cursos_service.model.Curso;
import com.mastermartini.cursos_service.model.EstadoCurso;
import com.mastermartini.cursos_service.model.Receta;
import com.mastermartini.cursos_service.model.TipoVideo;
import com.mastermartini.cursos_service.repository.CursoRepository;
import com.mastermartini.cursos_service.repository.RecetaRepository;
import com.mastermartini.cursos_service.service.AlmacenVideos;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoRepository cursos;
    private final RecetaRepository recetas;
    private final AlmacenVideos almacen;

    public CursoController(CursoRepository cursos, RecetaRepository recetas, AlmacenVideos almacen) {
        this.cursos = cursos;
        this.recetas = recetas;
        this.almacen = almacen;
    }

    @GetMapping
    public List<Curso> listar(@RequestParam(required = false) EstadoCurso estado) {
        return estado == null ? cursos.findAll() : cursos.findByEstado(estado);
    }

    @GetMapping("/{id}")
    public Curso obtener(@PathVariable Long id) {
        return buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Curso crear(@Valid @RequestBody CursoRequest r,
                       @RequestHeader("X-Usuario-Rol") String rol) {
        Curso c = new Curso();
        aplicar(c, r);
        c.setTipoVideo(TipoVideo.YOUTUBE);
        boolean publicaDirecto = rol.equals("ADMIN") || rol.equals("EMPRESA") || rol.equals("MODERADOR");
        c.setEstado(publicaDirecto ? EstadoCurso.APROBADO : EstadoCurso.PENDIENTE);
        return cursos.save(c);
    }

    /**
     * Sube un video desde el dispositivo. Solo ADMIN; queda publicado de inmediato.
     * Llega como multipart/form-data: campos de texto + el archivo en "archivo".
     */
    @PostMapping(value = "/subir", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Curso subir(@RequestHeader("X-Usuario-Rol") String rol,
                       @RequestParam String titulo,
                       @RequestParam String descripcion,
                       @RequestParam(required = false) String duracion,
                       @RequestParam String categoria,
                       @RequestParam String autorEmail,
                       @RequestParam("archivo") MultipartFile archivo) {
        if (!rol.equals("ADMIN"))
            throw new ApiException(HttpStatus.FORBIDDEN, "Solo un administrador puede subir archivos de video");
        exigir(titulo, "El título es obligatorio");
        exigir(descripcion, "La descripción es obligatoria");
        exigir(categoria, "La categoría es obligatoria");
        exigir(autorEmail, "Falta el autor");

        String nombreArchivo = almacen.guardar(archivo);
        try {
            Curso c = new Curso();
            c.setTitulo(titulo.trim());
            c.setDescripcion(descripcion.trim());
            c.setDuracion(duracion);
            c.setCategoria(categoria);
            c.setAutorEmail(autorEmail);
            c.setTipoVideo(TipoVideo.ARCHIVO);
            c.setArchivoVideo(nombreArchivo);
            c.setEstado(EstadoCurso.APROBADO);
            c.setVideoUrl("pendiente"); // se necesita el id para armar la ruta
            c = cursos.save(c);
            c.setVideoUrl("api/cursos/" + c.getId() + "/video");
            return cursos.save(c);
        } catch (RuntimeException e) {
            almacen.borrar(nombreArchivo); // no dejar el archivo huérfano si falló la base de datos
            throw e;
        }
    }

    /** Entrega el video con soporte de Range, para que el reproductor pueda adelantar y retroceder. */
    @GetMapping("/{id}/video")
    public ResponseEntity<Resource> video(@PathVariable Long id) {
        Curso c = buscar(id);
        if (c.getTipoVideo() != TipoVideo.ARCHIVO || c.getArchivoVideo() == null)
            throw new ApiException(HttpStatus.NOT_FOUND, "Este curso no tiene un video subido");
        Resource recurso = almacen.cargar(c.getArchivoVideo());
        MediaType tipo = MediaTypeFactory.getMediaType(recurso).orElse(MediaType.APPLICATION_OCTET_STREAM);
        return ResponseEntity.ok()
                .contentType(tipo)
                .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                .body(recurso);
    }

    @PutMapping("/{id}")
    public Curso editar(@PathVariable Long id, @Valid @RequestBody CursoRequest r) {
        Curso c = buscar(id);
        aplicar(c, r);
        return cursos.save(c);
    }

    @PatchMapping("/{id}/estado")
    public Curso cambiarEstado(@PathVariable Long id,
                               @RequestHeader("X-Usuario-Rol") String rol,
                               @Valid @RequestBody EstadoRequest r) {
        if (!rol.equals("ADMIN") && !rol.equals("MODERADOR"))
            throw new ApiException(HttpStatus.FORBIDDEN, "Solo moderador o administrador");
        Curso c = buscar(id);
        c.setEstado(r.estado());
        return cursos.save(c);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void eliminar(@PathVariable Long id, @RequestHeader("X-Usuario-Rol") String rol) {
        if (!rol.equals("ADMIN"))
            throw new ApiException(HttpStatus.FORBIDDEN, "Solo un administrador");
        Curso c = buscar(id);
        recetas.findByCursoId(id).ifPresent(recetas::delete);
        cursos.delete(c);
        if (c.getTipoVideo() == TipoVideo.ARCHIVO) almacen.borrar(c.getArchivoVideo());
    }

    @GetMapping("/{id}/receta")
    public Receta receta(@PathVariable Long id) {
        return recetas.findByCursoId(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Sin receta"));
    }

    @PutMapping("/{id}/receta")
    public Receta guardarReceta(@PathVariable Long id, @Valid @RequestBody RecetaRequest r) {
        buscar(id);
        Receta rec = recetas.findByCursoId(id).orElseGet(Receta::new);
        rec.setCursoId(id);
        rec.setTitulo(r.titulo());
        rec.setIngredientes(r.ingredientes());
        rec.setPasos(r.pasos());
        return recetas.save(rec);
    }

    private Curso buscar(Long id) {
        return cursos.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
    }

    private void exigir(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) throw new ApiException(HttpStatus.BAD_REQUEST, mensaje);
    }

    private void aplicar(Curso c, CursoRequest r) {
        c.setTitulo(r.titulo());
        c.setDescripcion(r.descripcion());
        c.setDuracion(r.duracion());
        c.setCategoria(r.categoria());
        // En un video subido la ruta la maneja el servidor; editar no debe pisarla
        if (c.getTipoVideo() != TipoVideo.ARCHIVO) c.setVideoUrl(r.videoUrl());
        c.setAutorEmail(r.autorEmail());
    }
}
