package edu.utvt.microservicio.service;

import edu.utvt.microservicio.dto.request.VentaRequest;
import edu.utvt.microservicio.dto.response.VentaResponse;

import java.util.List;

public interface VentaService {
    VentaResponse crearVenta(VentaRequest request);
    VentaResponse obtenerVenta(Long id);
    List<VentaResponse> listarVentas();
    VentaResponse actualizarVenta(Long id, VentaRequest request);
    void eliminarVenta(Long id);
}
