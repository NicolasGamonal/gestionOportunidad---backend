package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.dto.AsignarOportunidadRequestDTO;
import cl.duoc.gestionOportunidad.model.Oportunidad;
import cl.duoc.gestionOportunidad.service.OportunidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Oportunidad: CRUD y reasignacion de responsable.
@RestController
@RequestMapping("/api/oportunidades")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OportunidadController {

    private final OportunidadService oportunidadService;

    @GetMapping
    public ResponseEntity<List<Oportunidad>> listar(@RequestParam(required = false) Long usuarioId) {
        return ResponseEntity.ok(oportunidadService.listar(usuarioId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Oportunidad> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(oportunidadService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Oportunidad> crear(@Valid @RequestBody Oportunidad oportunidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(oportunidadService.crear(oportunidad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Oportunidad> actualizar(
            @PathVariable Long id,
            @RequestParam Long usuarioId,
            @Valid @RequestBody Oportunidad oportunidad) {
        return ResponseEntity.ok(oportunidadService.actualizar(id, oportunidad, usuarioId));
    }

    @PatchMapping("/{id}/asignar")
    public ResponseEntity<Oportunidad> reasignar(
            @PathVariable Long id,
            @RequestParam Long supervisorId,
            @Valid @RequestBody AsignarOportunidadRequestDTO request) {
        return ResponseEntity.ok(oportunidadService.reasignar(id, request, supervisorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        oportunidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
