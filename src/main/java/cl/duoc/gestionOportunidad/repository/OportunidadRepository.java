// OportunidadRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.Oportunidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface OportunidadRepository extends JpaRepository<Oportunidad, Long> {
    List<Oportunidad> findByResponsableId(Long responsableId);
    List<Oportunidad> findByEstado(String estado);
    List<Oportunidad> findByFechaEventoBetween(LocalDate inicio, LocalDate fin);
}
