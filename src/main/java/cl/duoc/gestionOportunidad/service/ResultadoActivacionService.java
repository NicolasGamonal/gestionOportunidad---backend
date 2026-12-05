package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.ResultadoActivacion;
import cl.duoc.gestionOportunidad.repository.ResultadoActivacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Logica de negocio de la entidad ResultadoActivacion.
@Service
@RequiredArgsConstructor
public class ResultadoActivacionService {

    private final ResultadoActivacionRepository resultadoRepository;

    public ResultadoActivacion obtenerPorOportunidad(Long opId) {
        return resultadoRepository.findByOportunidadId(opId).orElse(null);
    }

    public ResultadoActivacion guardar(ResultadoActivacion res) {
        return resultadoRepository.findByOportunidadId(res.getOportunidad().getId())
                .map(existente -> {
                    existente.setFechaRealizacion(res.getFechaRealizacion());
                    existente.setEstadoFinal(res.getEstadoFinal());
                    existente.setAsistentesReales(res.getAsistentesReales());
                    existente.setContactosGenerados(res.getContactosGenerados());
                    existente.setPersonasInteresadas(res.getPersonasInteresadas());
                    existente.setInscripcionesLogradas(res.getInscripcionesLogradas());
                    existente.setEvaluacionGeneral(res.getEvaluacionGeneral());
                    existente.setObservaciones(res.getObservaciones());
                    existente.setUsuarioId(res.getUsuarioId());
                    return resultadoRepository.save(existente);
                })
                .orElseGet(() -> resultadoRepository.save(res));
    }
}
