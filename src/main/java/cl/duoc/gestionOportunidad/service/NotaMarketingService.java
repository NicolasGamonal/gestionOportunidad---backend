package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.NotaMarketing;
import cl.duoc.gestionOportunidad.repository.NotaMarketingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// Logica de negocio de la entidad NotaMarketing.
@Service
@RequiredArgsConstructor
public class NotaMarketingService {

    private final NotaMarketingRepository notaMarketingRepository;

    public List<NotaMarketing> listarPorOportunidad(Long opId) {
        return notaMarketingRepository.findByOportunidadIdOrderByFechaCreacionDesc(opId);
    }

    public NotaMarketing guardar(NotaMarketing nota) {
        if (nota.getFechaCreacion() == null) nota.setFechaCreacion(LocalDateTime.now());
        return notaMarketingRepository.save(nota);
    }
}
