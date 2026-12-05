package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.Organizacion;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Organizacion.
@RestController
@RequestMapping("/api/organizaciones")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OrganizacionController {

    private final GestionComplementariaService service;

    @GetMapping
    public ResponseEntity<List<Organizacion>> listar() {
        return ResponseEntity.ok(service.listarOrganizaciones());
    }

    @PostMapping
    public ResponseEntity<Organizacion> crear(@Valid @RequestBody Organizacion org) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarOrganizacion(org));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Organizacion> actualizar(@PathVariable Long id, @Valid @RequestBody Organizacion org) {
        return ResponseEntity.ok(service.actualizarOrganizacion(id, org));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarOrganizacion(id);
        return ResponseEntity.noContent().build();
    }
}
