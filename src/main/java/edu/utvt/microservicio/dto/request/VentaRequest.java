package edu.utvt.microservicio.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor

    public class VentaRequest {

        @NotBlank
        @Size(max = 100)
        private String sucursal;

        @NotNull
        @PastOrPresent
        private LocalDate fechaVenta;

        @NotBlank
        @Size(max = 100)
        private String producto;

        @NotNull
        @Min(1)
        private Integer cantidad;

        @NotNull
        @DecimalMin(value = "0.01", inclusive = true)
        private BigDecimal precioUnitario;
    }

