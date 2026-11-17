package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.*;
import cl.duoc.gestionOportunidad.service.GestionComplementariaService;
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
public class GestionComplementariaController {

    private final GestionComplementariaService service;

    // Organizaciones
    @GetMapping("/organizaciones")
    public ResponseEntity<List<Organizacion>> listarOrg() { return ResponseEntity.ok(service.listarOrganizaciones()); }

    @PostMapping("/organizaciones")
    public ResponseEntity<Organizacion> crearOrg(@Valid @RequestBody Organizacion org) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarOrganizacion(org));
    }

    // Contactos
    @GetMapping("/contactos/organizacion/{orgId}")
    public ResponseEntity<List<Contacto>> listarContactos(@PathVariable Long orgId) {
        return ResponseEntity.ok(service.listarContactosPorOrg(orgId));
    }

    @PostMapping("/contactos")
    public ResponseEntity<Contacto> crearContacto(@Valid @RequestBody Contacto contacto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarContacto(contacto));
    }

    // Seguimientos
    @GetMapping("/seguimientos/oportunidad/{opId}")
    public ResponseEntity<List<Seguimiento>> listarSeguimientos(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarSeguimientos(opId));
    }

    @PostMapping("/seguimientos")
    public ResponseEntity<Seguimiento> crearSeguimiento(@Valid @RequestBody Seguimiento seg) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarSeguimiento(seg));
    }

    // Evidencias
    @GetMapping("/evidencias/oportunidad/{opId}")
    public ResponseEntity<List<Evidencia>> listarEvidencias(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarEvidencias(opId));
    }

    @PostMapping("/evidencias")
    public ResponseEntity<Evidencia> crearEvidencia(@RequestBody Evidencia ev) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarEvidencia(ev));
    }

    // Notas Marketing
    @GetMapping("/notas/oportunidad/{opId}")
    public ResponseEntity<List<NotaMarketing>> listarNotas(@PathVariable Long opId) {
        return ResponseEntity.ok(service.listarNotas(opId));
    }

    @PostMapping("/notas")
    public ResponseEntity<NotaMarketing> crearNota(@Valid @RequestBody NotaMarketing nota) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarNota(nota));
    }

    // Resultados Activación
    @GetMapping("/resultados/oportunidad/{opId}")
    public ResponseEntity<ResultadoActivacion> obtenerResultado(@PathVariable Long opId) {
        return ResponseEntity.ok(service.obtenerResultado(opId));
    }

    @PostMapping("/resultados")
    public ResponseEntity<ResultadoActivacion> guardarResultado(@Valid @RequestBody ResultadoActivacion res) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardarResultado(res));
    }
    @PutMapping("/organizaciones/{id}")
    public ResponseEntity<Organizacion> actualizarOrg(@PathVariable Long id, @Valid @RequestBody Organizacion org) {
        return ResponseEntity.ok(service.actualizarOrganizacion(id, org));
    }

    @DeleteMapping("/organizaciones/{id}")
    public ResponseEntity<Void> eliminarOrg(@PathVariable Long id) {
        service.eliminarOrganizacion(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/contactos")
    public ResponseEntity<List<Contacto>> listarTodosContactos() {
        return ResponseEntity.ok(service.listarTodosContactos());
    }

    @PutMapping("/contactos/{id}")
    public ResponseEntity<Contacto> actualizarContacto(@PathVariable Long id, @Valid @RequestBody Contacto contacto) {
        return ResponseEntity.ok(service.actualizarContacto(id, contacto));
    }

    @DeleteMapping("/contactos/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable Long id) {
        service.eliminarContacto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/seguimientos")
    public ResponseEntity<List<Seguimiento>> listarTodosSeguimientos() {
        return ResponseEntity.ok(service.listarTodosSeguimientos());
    }

    @PutMapping("/seguimientos/{id}")
    public ResponseEntity<Seguimiento> actualizarSeguimiento(@PathVariable Long id, @Valid @RequestBody Seguimiento seg) {
        return ResponseEntity.ok(service.actualizarSeguimiento(id, seg));
    }

    @DeleteMapping("/evidencias/{id}")
    public ResponseEntity<Void> eliminarEvidencia(@PathVariable Long id) {
        service.eliminarEvidencia(id);
        return ResponseEntity.noContent().build();
    }

}
