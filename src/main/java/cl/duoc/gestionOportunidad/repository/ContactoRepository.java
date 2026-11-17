// ContactoRepository.java
package cl.duoc.gestionOportunidad.repository;

import cl.duoc.gestionOportunidad.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
    List<Contacto> findByOrganizacionId(Long organizacionId);
}
