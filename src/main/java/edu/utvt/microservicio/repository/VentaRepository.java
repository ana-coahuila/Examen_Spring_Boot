package edu.utvt.microservicio.repository;

import edu.utvt.microservicio.entities.Venta;
import edu.utvt.microservicio.projection.VentaBasicProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    // Proyección con paginación
    Page<VentaBasicProjection> findAllBy(Pageable pageable);

    // Si quieres filtrar por sucursal y paginar
    Page<VentaBasicProjection> findBySucursal(String sucursal, Pageable pageable);
}
