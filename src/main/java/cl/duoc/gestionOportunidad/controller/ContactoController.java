package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.Contacto;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Contacto.
@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ContactoController {

    private final GestionComplementariaService service;

    @GetMapping
    public ResponseEntity<List<Contacto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodosContactos());
    }

    @GetMapping("/organizacion/{orgId}")
    public ResponseEntity<List<Contacto>> listarPorOrganizacion(@PathVariable Long orgId) {
        return ResponseEntity.ok(service.listarContactosPorOrg(orgId));
    }

    @PostMapping
    public ResponseEntity<Contacto> crear(@Valid @RequestBody Contacto contacto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarContacto(contacto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contacto> actualizar(@PathVariable Long id, @Valid @RequestBody Contacto contacto) {
        return ResponseEntity.ok(service.actualizarContacto(id, contacto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarContacto(id);
        return ResponseEntity.noContent().build();
    }
}
