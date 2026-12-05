package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.dto.DashboardResumenDTO;
import cl.duoc.gestionOportunidad.service.OportunidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controller del resumen del dashboard (no es una entidad, es un reporte).
@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DashboardController {

    private final OportunidadService oportunidadService;

    @GetMapping("/resumen")
    public ResponseEntity<DashboardResumenDTO> resumen(@RequestParam(required = false) Long usuarioId) {
        return ResponseEntity.ok(oportunidadService.obtenerResumenDashboard(usuarioId));
    }
}
