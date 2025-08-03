package edu.utvt.microservicio.dto.response;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class VentaResponse {



        private Long id;
        private String sucursal;
        private LocalDate fechaVenta;
        private String producto;
        private Integer cantidad;
        private BigDecimal precioUnitario;
    }



