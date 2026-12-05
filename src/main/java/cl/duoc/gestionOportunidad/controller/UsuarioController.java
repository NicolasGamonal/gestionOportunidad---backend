package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.model.Usuario;
import cl.duoc.gestionOportunidad.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controller de la entidad Usuario: consulta de usuarios.
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UsuarioController {

    private final AuthService authService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(authService.listarUsuarios());
    }
}
