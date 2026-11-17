package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.dto.AsignarOportunidadRequestDTO;
import cl.duoc.gestionOportunidad.dto.DashboardResumenDTO;
import cl.duoc.gestionOportunidad.model.Oportunidad;
import cl.duoc.gestionOportunidad.service.OportunidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OportunidadController {

    private final OportunidadService oportunidadService;

    @GetMapping("/oportunidades")
    public ResponseEntity<List<Oportunidad>> listar(@RequestParam(required = false) Long usuarioId) {
        return ResponseEntity.ok(oportunidadService.listar(usuarioId));
    }

    @GetMapping("/oportunidades/{id}")
    public ResponseEntity<Oportunidad> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(oportunidadService.obtenerPorId(id));
    }

    @PostMapping("/oportunidades")
    public ResponseEntity<Oportunidad> crear(@Valid @RequestBody Oportunidad oportunidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(oportunidadService.crear(oportunidad));
    }

    @PutMapping("/oportunidades/{id}")
    public ResponseEntity<Oportunidad> actualizar(
            @PathVariable Long id,
            @RequestParam Long usuarioId,
            @Valid @RequestBody Oportunidad oportunidad) {
        return ResponseEntity.ok(oportunidadService.actualizar(id, oportunidad, usuarioId));
    }

    @PatchMapping("/oportunidades/{id}/asignar")
    public ResponseEntity<Oportunidad> reasignar(
            @PathVariable Long id,
            @RequestParam Long supervisorId,
            @Valid @RequestBody AsignarOportunidadRequestDTO request) {
        return ResponseEntity.ok(oportunidadService.reasignar(id, request, supervisorId));
    }

    @GetMapping("/dashboard/resumen")
    public ResponseEntity<DashboardResumenDTO> dashboard(@RequestParam(required = false) Long usuarioId) {
        return ResponseEntity.ok(oportunidadService.obtenerResumenDashboard(usuarioId));
    }

    @DeleteMapping("/oportunidades/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        oportunidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
