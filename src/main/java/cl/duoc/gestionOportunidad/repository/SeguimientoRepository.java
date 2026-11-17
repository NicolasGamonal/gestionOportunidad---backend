// SeguimientoRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface SeguimientoRepository extends JpaRepository<Seguimiento, Long> {
    List<Seguimiento> findByOportunidadIdOrderByFechaHoraDesc(Long oportunidadId);
    List<Seguimiento> findByFechaProximoSeguimientoBefore(LocalDate fecha);
}
