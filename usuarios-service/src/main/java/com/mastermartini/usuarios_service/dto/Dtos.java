package com.mastermartini.usuarios_service.dto;

import com.mastermartini.usuarios_service.model.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Dtos {

    public record RegisterRequest(
            @NotBlank String nombre,
            @Email @NotBlank String email,
            @NotBlank @Size(min = 6, message = "Mínimo 6 caracteres") String password) {}

    public record LoginRequest(
            @NotBlank String email,
            @NotBlank String password) {}

    // password es opcional: si viene null o vacío no se cambia
    public record UpdateRequest(
            @NotBlank String nombre,
            String password) {}

    public record CambiarRolRequest(@NotNull Rol rol) {}

    public record RecuperarRequest(@Email @NotBlank String email) {}

    public record ConfirmarRecuperacionRequest(
            @Email @NotBlank String email,
            @NotBlank String codigo,
            @NotBlank @Size(min = 6, message = "Mínimo 6 caracteres") String nuevaPassword) {}

    public record UsuarioResponse(Long id, String nombre, String email, Rol rol) {}
}