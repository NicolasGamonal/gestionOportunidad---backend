package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.Evidencia;
import cl.duoc.gestionOportunidad.repository.EvidenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// Logica de negocio de la entidad Evidencia.
@Service
@RequiredArgsConstructor
public class EvidenciaService {

    private final EvidenciaRepository evidenciaRepository;

    public List<Evidencia> listarPorOportunidad(Long opId) {
        return evidenciaRepository.findByOportunidadId(opId);
    }

    public Evidencia guardar(Evidencia ev) {
        if (ev.getFechaCaptura() == null) ev.setFechaCaptura(LocalDateTime.now());
        return evidenciaRepository.save(ev);
    }

    public void eliminar(Long id) {
        evidenciaRepository.deleteById(id);
    }
}
