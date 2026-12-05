package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.NotaMarketing;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad NotaMarketing.
@RestController
@RequestMapping("/api/notas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class NotaMarketingController {

    private final GestionComplementariaService service;

    @GetMapping("/oportunidad/{opId}")
    public ResponseEntity<List<NotaMarketing>> listarPorOportunidad(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarNotas(opId));
    }

    @PostMapping
    public ResponseEntity<NotaMarketing> crear(@Valid @RequestBody NotaMarketing nota) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarNota(nota));
    }
}
