package edu.utvt.microservicio.entities;


import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Sucursal {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, length = 100)
        private String sucursal;

        @Column(nullable = false)
        private LocalDate fechaVenta;

        @Column(nullable = false, length = 100)
        private String producto;

        @Column(nullable = false)
        private Integer cantidad;

        @Column(nullable = false, precision = 10, scale = 2)
        private BigDecimal precioUnitario;
    }




