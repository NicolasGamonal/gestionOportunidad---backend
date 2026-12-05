package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.Seguimiento;
import cl.duoc.gestionOportunidad.repository.SeguimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// Logica de negocio de la entidad Seguimiento.
@Service
@RequiredArgsConstructor
public class SeguimientoService {

    private final SeguimientoRepository seguimientoRepository;

    public List<Seguimiento> listarTodos() {
        return seguimientoRepository.findAll();
    }

    public List<Seguimiento> listarPorOportunidad(Long opId) {
        return seguimientoRepository.findByOportunidadIdOrderByFechaHoraDesc(opId);
    }

    public Seguimiento guardar(Seguimiento seg) {
        if (seg.getFechaHora() == null) seg.setFechaHora(LocalDateTime.now());
        return seguimientoRepository.save(seg);
    }

    public Seguimiento actualizar(Long id, Seguimiento datos) {
        Seguimiento existente = seguimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado"));
        existente.setTipoAccion(datos.getTipoAccion());
        existente.setResultado(datos.getResultado());
        existente.setProximaAccion(datos.getProximaAccion());
        existente.setFechaProximoSeguimiento(datos.getFechaProximoSeguimiento());
        existente.setObservaciones(datos.getObservaciones());
        return seguimientoRepository.save(existente);
    }
}
