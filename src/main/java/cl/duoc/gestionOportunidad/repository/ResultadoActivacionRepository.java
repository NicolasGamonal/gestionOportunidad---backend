// ResultadoActivacionRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.ResultadoActivacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ResultadoActivacionRepository extends JpaRepository<ResultadoActivacion, Long> {
    Optional<ResultadoActivacion> findByOportunidadId(Long oportunidadId);
}
