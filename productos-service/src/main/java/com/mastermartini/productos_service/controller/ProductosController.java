package com.mastermartini.productos_service.controller;

import com.mastermartini.productos_service.dto.Dtos.ActualizarStockRequest;
import com.mastermartini.productos_service.dto.Dtos.ProductoRequest;
import com.mastermartini.productos_service.dto.Dtos.ProductoResponse;
import com.mastermartini.productos_service.exception.ApiException;
import com.mastermartini.productos_service.service.ProductosService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductosController {

    private final ProductosService service;

    public ProductosController(ProductosService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductoResponse> listar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String buscar) {
        if (categoria != null && !categoria.isBlank()) {
            return service.buscarPorCategoria(categoria);
        }
        if (buscar != null && !buscar.isBlank()) {
            return service.buscarPorNombre(buscar);
        }
        return service.listarActivos();
    }

    @GetMapping("/admin/todos")
    public List<ProductoResponse> listarTodos(@RequestHeader("X-Usuario-Rol") String rol) {
        validarGestion(rol);
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ProductoResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoResponse crear(@RequestHeader("X-Usuario-Rol") String rol,
                                  @Valid @RequestBody ProductoRequest r) {
        validarGestion(rol);
        return service.crear(r);
    }

    @PutMapping("/{id}")
    public ProductoResponse actualizar(@PathVariable Long id,
                                       @RequestHeader("X-Usuario-Rol") String rol,
                                       @Valid @RequestBody ProductoRequest r) {
        validarGestion(rol);
        return service.actualizar(id, r);
    }

    @PatchMapping("/{id}/stock")
    public ProductoResponse actualizarStock(@PathVariable Long id,
                                            @RequestHeader("X-Usuario-Rol") String rol,
                                            @Valid @RequestBody ActualizarStockRequest r) {
        validarGestion(rol);
        return service.actualizarStock(id, r);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id,
                         @RequestHeader("X-Usuario-Rol") String rol) {
        if (!"ADMIN".equalsIgnoreCase(rol)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Solo un administrador puede eliminar productos");
        }
        service.eliminar(id);
    }

    private void validarGestion(String rol) {
        if (!"ADMIN".equalsIgnoreCase(rol) && !"MODERADOR".equalsIgnoreCase(rol)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Acceso denegado: requiere rol ADMIN o MODERADOR");
        }
    }
}