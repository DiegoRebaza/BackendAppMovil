package com.mastermartini.productos_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class Dtos {

    public record ProductoRequest(
            @NotBlank(message = "El nombre es obligatorio") String nombre,
            @NotBlank(message = "La categoría es obligatoria") String categoria,
            String subcategoria,
            @NotBlank(message = "El formato es obligatorio") String formato,
            String descripcion,
            @NotNull @PositiveOrZero(message = "El precio no puede ser negativo") BigDecimal precio,
            @NotNull @Min(value = 0, message = "El stock no puede ser negativo") Integer stock
    ) {}

    public record ActualizarStockRequest(
            @NotNull @Min(value = 0, message = "El stock no puede ser negativo") Integer stock
    ) {}

    public record ProductoResponse(
            Long id,
            String nombre,
            String categoria,
            String subcategoria,
            String formato,
            String descripcion,
            BigDecimal precio,
            Integer stock,
            Boolean activo
    ) {}
}