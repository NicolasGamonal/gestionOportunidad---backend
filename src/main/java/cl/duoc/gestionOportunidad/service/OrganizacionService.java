package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.exception.BusinessException;
import cl.duoc.gestionOportunidad.model.Organizacion;
import cl.duoc.gestionOportunidad.repository.OrganizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Logica de negocio de la entidad Organizacion.
@Service
@RequiredArgsConstructor
public class OrganizacionService {

    private final OrganizacionRepository organizacionRepository;

    public List<Organizacion> listar() {
        return organizacionRepository.findAll();
    }

    public Organizacion guardar(Organizacion org) {
        return organizacionRepository.save(org);
    }

    public Organizacion actualizar(Long id, Organizacion datos) {
        Organizacion existente = organizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organización no encontrada"));
        existente.setNombre(datos.getNombre());
        existente.setTipo(datos.getTipo());
        existente.setRubro(datos.getRubro());
        existente.setComuna(datos.getComuna());
        return organizacionRepository.save(existente);
    }

    public void eliminar(Long id) {
        try {
            organizacionRepository.deleteById(id);
        } catch (Exception e) {
            throw new BusinessException(
                    "Tiene oportunidades o contactos con historial asociado; no se puede eliminar."
            );
        }
    }
}
