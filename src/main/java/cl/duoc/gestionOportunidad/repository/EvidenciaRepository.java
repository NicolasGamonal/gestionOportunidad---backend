// EvidenciaRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.Evidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EvidenciaRepository extends JpaRepository<Evidencia, Long> {
    List<Evidencia> findByOportunidadId(Long oportunidadId);
}
