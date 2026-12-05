package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.Evidencia;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Evidencia.
@RestController
@RequestMapping("/api/evidencias")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EvidenciaController {

    private final GestionComplementariaService service;

    @GetMapping("/oportunidad/{opId}")
    public ResponseEntity<List<Evidencia>> listarPorOportunidad(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarEvidencias(opId));
    }

    @PostMapping
    public ResponseEntity<Evidencia> crear(@RequestBody Evidencia ev) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarEvidencia(ev));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarEvidencia(id);
        return ResponseEntity.noContent().build();
    }
}
