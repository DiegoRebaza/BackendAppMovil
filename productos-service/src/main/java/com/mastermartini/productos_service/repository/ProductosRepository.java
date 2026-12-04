package com.mastermartini.productos_service.repository;

import com.mastermartini.productos_service.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductosRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByActivoTrue();
    List<Producto> findByCategoriaIgnoreCaseAndActivoTrue(String categoria);
    List<Producto> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);
    boolean existsByNombreIgnoreCaseAndFormatoIgnoreCase(String nombre, String formato);
}