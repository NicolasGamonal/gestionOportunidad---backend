package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.dto.LoginRequestDTO;
import cl.duoc.gestionOportunidad.exception.BusinessException;
import cl.duoc.gestionOportunidad.model.Usuario;
import cl.duoc.gestionOportunidad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public Usuario login(LoginRequestDTO request) {
        return usuarioRepository.findByCorreoAndPasswordAndActivoTrue(request.getCorreo(), request.getPassword())
                .orElseThrow(() -> new BusinessException("Credenciales ficticias incorrectas o cuenta inactiva"));
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
