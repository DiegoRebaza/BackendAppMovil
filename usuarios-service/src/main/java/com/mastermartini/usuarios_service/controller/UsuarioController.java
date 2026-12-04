package com.mastermartini.usuarios_service.controller;

import com.mastermartini.usuarios_service.dto.Dtos.CambiarRolRequest;
import com.mastermartini.usuarios_service.dto.Dtos.ConfirmarRecuperacionRequest;
import com.mastermartini.usuarios_service.dto.Dtos.LoginRequest;
import com.mastermartini.usuarios_service.dto.Dtos.RecuperarRequest;
import com.mastermartini.usuarios_service.dto.Dtos.RegisterRequest;
import com.mastermartini.usuarios_service.dto.Dtos.UpdateRequest;
import com.mastermartini.usuarios_service.dto.Dtos.UsuarioResponse;
import com.mastermartini.usuarios_service.exception.ApiException;
import com.mastermartini.usuarios_service.model.Rol;
import com.mastermartini.usuarios_service.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse register(@Valid @RequestBody RegisterRequest r) {
        return service.registrar(r);
    }

    @PostMapping("/login")
    public UsuarioResponse login(@Valid @RequestBody LoginRequest r) {
        return service.login(r);
    }

    @PostMapping("/recuperar")
    public Map<String, String> recuperar(@Valid @RequestBody RecuperarRequest r) {
        return service.solicitarRecuperacion(r.email());
    }

    @PostMapping("/recuperar/confirmar")
    public Map<String, String> confirmar(@Valid @RequestBody ConfirmarRecuperacionRequest r) {
        service.confirmarRecuperacion(r);
        return Map.of("mensaje", "Contraseña actualizada");
    }

    @GetMapping("/{id}")
    public UsuarioResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public UsuarioResponse actualizar(@PathVariable Long id, @Valid @RequestBody UpdateRequest r) {
        return service.actualizar(id, r);
    }

    @GetMapping
    public List<UsuarioResponse> listar(@RequestHeader("X-Usuario-Rol") Rol rol) {
        soloAdmin(rol);
        return service.listar();
    }

    @PutMapping("/{id}/rol")
    public UsuarioResponse cambiarRol(@PathVariable Long id,
                                      @RequestHeader("X-Usuario-Rol") Rol rol,
                                      @Valid @RequestBody CambiarRolRequest r) {
        soloAdmin(rol);
        return service.cambiarRol(id, r.rol());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id, @RequestHeader("X-Usuario-Rol") Rol rol) {
        soloAdmin(rol);
        service.eliminar(id);
    }

    private void soloAdmin(Rol rol) {
        if (rol != Rol.ADMIN)
            throw new ApiException(HttpStatus.FORBIDDEN, "Solo un administrador");
    }
}