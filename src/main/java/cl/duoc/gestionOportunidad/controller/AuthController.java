package cl.duoc.gestionOportunidad.controller;

import cl.duoc.gestionOportunidad.dto.LoginRequestDTO;
import cl.duoc.gestionOportunidad.model.Usuario;
import cl.duoc.gestionOportunidad.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controller de autenticacion: solo el login.
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@Valid @RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
