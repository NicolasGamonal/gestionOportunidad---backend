package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.exception.BusinessException;
import cl.duoc.gestionOportunidad.model.Contacto;
import cl.duoc.gestionOportunidad.repository.ContactoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Logica de negocio de la entidad Contacto.
@Service
@RequiredArgsConstructor
public class ContactoService {

    private final ContactoRepository contactoRepository;

    public List<Contacto> listarTodos() {
        return contactoRepository.findAll();
    }

    public List<Contacto> listarPorOrganizacion(Long orgId) {
        return contactoRepository.findByOrganizacionId(orgId);
    }

    public Contacto guardar(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    public Contacto actualizar(Long id, Contacto datos) {
        Contacto existente = contactoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contacto no encontrado"));
        existente.setNombre(datos.getNombre());
        existente.setCargo(datos.getCargo());
        existente.setArea(datos.getArea());
        existente.setCorreo(datos.getCorreo());
        existente.setTelefono(datos.getTelefono());
        existente.setMedioPreferente(datos.getMedioPreferente());
        if (datos.getOrganizacion() != null) {
            existente.setOrganizacion(datos.getOrganizacion());
        }
        return contactoRepository.save(existente);
    }

    public void eliminar(Long id) {
        try {
            contactoRepository.deleteById(id);
        } catch (Exception e) {
            throw new BusinessException(
                    "Este contacto figura en el historial de gestiones; no se puede eliminar."
            );
        }
    }
}
