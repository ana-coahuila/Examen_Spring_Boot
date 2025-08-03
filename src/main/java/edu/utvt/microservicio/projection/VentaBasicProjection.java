package edu.utvt.microservicio.projection;

import java.math.BigDecimal;
import java.time.LocalDate;
public interface VentaBasicProjection {

    Long getId();
    String getSucursal();
    LocalDate getFechaVenta();
    String getProducto();
    Integer getCantidad();
    BigDecimal getPrecioUnitario();
}
