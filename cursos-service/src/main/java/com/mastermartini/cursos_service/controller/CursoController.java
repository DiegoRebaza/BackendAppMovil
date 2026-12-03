package com.mastermartini.cursos_service.controller;

import com.mastermartini.cursos_service.dto.Dtos.CursoRequest;
import com.mastermartini.cursos_service.dto.Dtos.EstadoRequest;
import com.mastermartini.cursos_service.dto.Dtos.RecetaRequest;
import com.mastermartini.cursos_service.exception.ApiException;
import com.mastermartini.cursos_service.model.Curso;
import com.mastermartini.cursos_service.model.EstadoCurso;
import com.mastermartini.cursos_service.model.Receta;
import com.mastermartini.cursos_service.repository.CursoRepository;
import com.mastermartini.cursos_service.repository.RecetaRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoRepository cursos;
    private final RecetaRepository recetas;

    public CursoController(CursoRepository cursos, RecetaRepository recetas) {
        this.cursos = cursos;
        this.recetas = recetas;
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
        boolean publicaDirecto = rol.equals("ADMIN") || rol.equals("EMPRESA") || rol.equals("MODERADOR");
        c.setEstado(publicaDirecto ? EstadoCurso.APROBADO : EstadoCurso.PENDIENTE);
        return cursos.save(c);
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

    private void aplicar(Curso c, CursoRequest r) {
        c.setTitulo(r.titulo());
        c.setDescripcion(r.descripcion());
        c.setDuracion(r.duracion());
        c.setCategoria(r.categoria());
        c.setVideoUrl(r.videoUrl());
        c.setAutorEmail(r.autorEmail());
    }
}
