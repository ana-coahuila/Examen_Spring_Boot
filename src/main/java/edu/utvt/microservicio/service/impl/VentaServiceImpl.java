package edu.utvt.microservicio.service.impl;
import edu.utvt.microservicio.dto.request.VentaRequest;
import edu.utvt.microservicio.dto.response.VentaResponse;
import edu.utvt.microservicio.entities.Venta;
import edu.utvt.microservicio.repository.VentaRepository;
import edu.utvt.microservicio.service.VentaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
    public class VentaServiceImpl implements VentaService {

        private final VentaRepository ventaRepository;

        public VentaServiceImpl(VentaRepository ventaRepository) {
            this.ventaRepository = ventaRepository;
        }

        @Override
        public VentaResponse crearVenta(VentaRequest request) {
            Venta venta = mapToEntity(request);
            return mapToResponse(ventaRepository.save(venta));
        }

        @Override
        public VentaResponse obtenerVenta(Long id) {
            Venta venta = ventaRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Venta no encontrada con ID: " + id));
            return mapToResponse(venta);
        }

        @Override
        public List<VentaResponse> listarVentas() {
            return ventaRepository.findAll()
                    .stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());
        }

        @Override
        public VentaResponse actualizarVenta(Long id, VentaRequest request) {
            Venta venta = ventaRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Venta no encontrada con ID: " + id));

            venta.setSucursal(request.getSucursal());
            venta.setFechaVenta(request.getFechaVenta());
            venta.setProducto(request.getProducto());
            venta.setCantidad(request.getCantidad());
            venta.setPrecioUnitario(request.getPrecioUnitario());

            return mapToResponse(ventaRepository.save(venta));
        }

        @Override
        public void eliminarVenta(Long id) {
            Venta venta = ventaRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Venta no encontrada con ID: " + id));
            ventaRepository.delete(venta);
        }

        // 🔄 Mapear Request a Entity
        private Venta mapToEntity(VentaRequest dto) {
            return new Venta(null,
                    dto.getSucursal(),
                    dto.getFechaVenta(),
                    dto.getProducto(),
                    dto.getCantidad(),
                    dto.getPrecioUnitario());
        }

        // 🔄 Mapear Entity a Response
        private VentaResponse mapToResponse(Venta venta) {
            return new VentaResponse(
                    venta.getId(),
                    venta.getSucursal(),
                    venta.getFechaVenta(),
                    venta.getProducto(),
                    venta.getCantidad(),
                    venta.getPrecioUnitario());
        }
    }




