package com.mastermartini.usuarios_service.service;

import com.mastermartini.usuarios_service.dto.Dtos.ConfirmarRecuperacionRequest;
import com.mastermartini.usuarios_service.dto.Dtos.LoginRequest;
import com.mastermartini.usuarios_service.dto.Dtos.RegisterRequest;
import com.mastermartini.usuarios_service.dto.Dtos.UpdateRequest;
import com.mastermartini.usuarios_service.dto.Dtos.UsuarioResponse;
import com.mastermartini.usuarios_service.exception.*;
import com.mastermartini.usuarios_service.model.Rol;
import com.mastermartini.usuarios_service.model.Usuario;
import com.mastermartini.usuarios_service.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public UsuarioResponse registrar(RegisterRequest r) {
        if (repo.existsByEmail(r.email()))
            throw new ApiException(HttpStatus.CONFLICT, "El usuario ya existe");
        Usuario u = new Usuario();
        u.setNombre(r.nombre());
        u.setEmail(r.email());
        u.setPasswordHash(encoder.encode(r.password()));
        u.setRol(Rol.USUARIO);
        return aDto(repo.save(u));
    }

    public UsuarioResponse login(LoginRequest r) {
        Usuario u = repo.findByEmail(r.email())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        if (!encoder.matches(r.password(), u.getPasswordHash()))
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        return aDto(u);
    }

    public UsuarioResponse obtener(Long id) {
        return aDto(buscar(id));
    }

    public List<UsuarioResponse> listar() {
        return repo.findAll().stream().map(this::aDto).toList();
    }

    public UsuarioResponse actualizar(Long id, UpdateRequest r) {
        Usuario u = buscar(id);
        u.setNombre(r.nombre());
        if (r.password() != null && !r.password().isBlank()) {
            if (r.password().length() < 6)
                throw new ApiException(HttpStatus.BAD_REQUEST, "La contraseña debe tener mínimo 6 caracteres");
            u.setPasswordHash(encoder.encode(r.password()));
        }
        return aDto(repo.save(u));
    }

    public UsuarioResponse cambiarRol(Long id, Rol rol) {
        Usuario u = buscar(id);
        u.setRol(rol);
        return aDto(repo.save(u));
    }

    public void eliminar(Long id) {
        repo.delete(buscar(id));
    }

    // Sin envío de correo: el código vuelve en la respuesta (solo para proyecto/demo)
    public Map<String, String> solicitarRecuperacion(String email) {
        Usuario u = repo.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Email no registrado"));
        String codigo = String.format("%06d", new SecureRandom().nextInt(1_000_000));
        u.setCodigoRecuperacion(codigo);
        u.setCodigoExpira(LocalDateTime.now().plusMinutes(15));
        repo.save(u);
        return Map.of("mensaje", "Código generado", "codigo", codigo);
    }

    public void confirmarRecuperacion(ConfirmarRecuperacionRequest r) {
        Usuario u = repo.findByEmail(r.email())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Email no registrado"));
        boolean valido = u.getCodigoRecuperacion() != null
                && u.getCodigoRecuperacion().equals(r.codigo())
                && u.getCodigoExpira() != null
                && u.getCodigoExpira().isAfter(LocalDateTime.now());
        if (!valido)
            throw new ApiException(HttpStatus.BAD_REQUEST, "Código inválido o expirado");
        u.setPasswordHash(encoder.encode(r.nuevaPassword()));
        u.setCodigoRecuperacion(null);
        u.setCodigoExpira(null);
        repo.save(u);
    }

    private Usuario buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    private UsuarioResponse aDto(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getEmail(), u.getRol());
    }
}