package edu.utvt.microservicio.controller;
import edu.utvt.microservicio.dto.request.VentaRequest;
import edu.utvt.microservicio.dto.response.VentaResponse;
import edu.utvt.microservicio.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

        private final VentaService ventaService;

        public VentaController(VentaService ventaService) {
            this.ventaService = ventaService;
        }

        @PostMapping
        public VentaResponse crear(@Valid @RequestBody VentaRequest request) {
            return ventaService.crearVenta(request);
        }

        @GetMapping("/{id}")
        public VentaResponse obtener(@PathVariable Long id) {
            return ventaService.obtenerVenta(id);
        }

        @GetMapping
        public List<VentaResponse> listar() {
            return ventaService.listarVentas();
        }

        @PutMapping("/{id}")
        public VentaResponse actualizar(@PathVariable Long id, @Valid @RequestBody VentaRequest request) {
            return ventaService.actualizarVenta(id, request);
        }

        @DeleteMapping("/{id}")
        public void eliminar(@PathVariable Long id) {
            ventaService.eliminarVenta(id);
        }
    }

