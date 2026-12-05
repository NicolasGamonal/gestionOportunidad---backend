package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.Seguimiento;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Seguimiento.
@RestController
@RequestMapping("/api/seguimientos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SeguimientoController {

    private final GestionComplementariaService service;

    @GetMapping
    public ResponseEntity<List<Seguimiento>> listarTodos() {
        return ResponseEntity.ok(service.listarTodosSeguimientos());
    }

    @GetMapping("/oportunidad/{opId}")
    public ResponseEntity<List<Seguimiento>> listarPorOportunidad(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarSeguimientos(opId));
    }

    @PostMapping
    public ResponseEntity<Seguimiento> crear(@Valid @RequestBody Seguimiento seg) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarSeguimiento(seg));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seguimiento> actualizar(@PathVariable Long id, @Valid @RequestBody Seguimiento seg) {
        return ResponseEntity.ok(service.actualizarSeguimiento(id, seg));
    }
}
