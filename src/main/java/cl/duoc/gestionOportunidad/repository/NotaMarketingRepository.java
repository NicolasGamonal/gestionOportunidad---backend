// NotaMarketingRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.NotaMarketing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotaMarketingRepository extends JpaRepository<NotaMarketing, Long> {
    List<NotaMarketing> findByOportunidadIdOrderByFechaCreacionDesc(Long oportunidadId);
}
