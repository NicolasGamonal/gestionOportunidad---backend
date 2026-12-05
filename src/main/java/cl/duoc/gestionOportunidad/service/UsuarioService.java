package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.Usuario;
import cl.duoc.gestionOportunidad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Logica de negocio de la entidad Usuario (consulta de usuarios).
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }
}
