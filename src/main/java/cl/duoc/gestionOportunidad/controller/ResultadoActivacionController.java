package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.ResultadoActivacion;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controller de la entidad ResultadoActivacion.
@RestController
@RequestMapping("/api/resultados")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ResultadoActivacionController {

    private final GestionComplementariaService service;

    @GetMapping("/oportunidad/{opId}")
    public ResponseEntity<ResultadoActivacion> obtenerPorOportunidad(@PathVariable Long opId) {
        return ResponseEntity.ok(service.obtenerResultado(opId));
    }

    @PostMapping
    public ResponseEntity<ResultadoActivacion> guardar(@Valid @RequestBody ResultadoActivacion res) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarResultado(res));
    }
}
