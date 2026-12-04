package com.mastermartini.productos_service.service;

import com.mastermartini.productos_service.dto.Dtos.ActualizarStockRequest;
import com.mastermartini.productos_service.dto.Dtos.ProductoRequest;
import com.mastermartini.productos_service.dto.Dtos.ProductoResponse;
import com.mastermartini.productos_service.exception.ApiException;
import com.mastermartini.productos_service.model.Producto;
import com.mastermartini.productos_service.repository.ProductosRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosService {

    private final ProductosRepository repo;

    public ProductosService(ProductosRepository repo) {
        this.repo = repo;
    }

    public List<ProductoResponse> listarActivos() {
        return repo.findByActivoTrue().stream().map(this::aDto).toList();
    }

    public List<ProductoResponse> listarTodos() {
        return repo.findAll().stream().map(this::aDto).toList();
    }

    public List<ProductoResponse> buscarPorCategoria(String categoria) {
        return repo.findByCategoriaIgnoreCaseAndActivoTrue(categoria).stream().map(this::aDto).toList();
    }

    public List<ProductoResponse> buscarPorNombre(String nombre) {
        return repo.findByNombreContainingIgnoreCaseAndActivoTrue(nombre).stream().map(this::aDto).toList();
    }

    public ProductoResponse obtener(Long id) {
        return aDto(buscar(id));
    }

    public ProductoResponse crear(ProductoRequest r) {
        if (repo.existsByNombreIgnoreCaseAndFormatoIgnoreCase(r.nombre(), r.formato())) {
            throw new ApiException(HttpStatus.CONFLICT, "Ya existe un producto con ese nombre y formato");
        }
        Producto p = new Producto();
        mapearDatos(p, r);
        p.setActivo(true);
        return aDto(repo.save(p));
    }

    public ProductoResponse actualizar(Long id, ProductoRequest r) {
        Producto p = buscar(id);
        mapearDatos(p, r);
        return aDto(repo.save(p));
    }

    public ProductoResponse actualizarStock(Long id, ActualizarStockRequest r) {
        Producto p = buscar(id);
        p.setStock(r.stock());
        return aDto(repo.save(p));
    }

    public void eliminar(Long id) {
        Producto p = buscar(id);
        // Borrado lógico para mantener integridad histórica de pedidos
        p.setActivo(false);
        repo.save(p);
    }

    private void mapearDatos(Producto p, ProductoRequest r) {
        p.setNombre(r.nombre());
        p.setCategoria(r.categoria());
        p.setSubcategoria(r.subcategoria());
        p.setFormato(r.formato());
        p.setDescripcion(r.descripcion());
        p.setPrecio(r.precio());
        p.setStock(r.stock());
    }

    private Producto buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    private ProductoResponse aDto(Producto p) {
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getCategoria(),
                p.getSubcategoria(),
                p.getFormato(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                p.getActivo()
        );
    }
} 