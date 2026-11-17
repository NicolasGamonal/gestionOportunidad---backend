package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.model.*;
import cl.duoc.gestionOportunidad.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GestionComplementariaService {

    private final OrganizacionRepository organizacionRepository;
    private final ContactoRepository contactoRepository;
    private final SeguimientoRepository seguimientoRepository;
    private final EvidenciaRepository evidenciaRepository;
    private final NotaMarketingRepository notaMarketingRepository;
    private final ResultadoActivacionRepository resultadoRepository;

    // Organizaciones
    public List<Organizacion> listarOrganizaciones() {
        return organizacionRepository.findAll();
    }

    public Organizacion guardarOrganizacion(Organizacion org) {
        return organizacionRepository.save(org);
    }

    // Contactos
    public List<Contacto> listarContactosPorOrg(Long orgId) {
        return contactoRepository.findByOrganizacionId(orgId);
    }

    public Contacto guardarContacto(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    // Seguimientos
    public List<Seguimiento> listarSeguimientos(Long opId) {
        return seguimientoRepository.findByOportunidadIdOrderByFechaHoraDesc(opId);
    }

    public Seguimiento guardarSeguimiento(Seguimiento seg) {
        if (seg.getFechaHora() == null) seg.setFechaHora(LocalDateTime.now());
        return seguimientoRepository.save(seg);
    }

    // Evidencias
    public List<Evidencia> listarEvidencias(Long opId) {
        return evidenciaRepository.findByOportunidadId(opId);
    }

    public Evidencia guardarEvidencia(Evidencia ev) {
        if (ev.getFechaCaptura() == null) ev.setFechaCaptura(LocalDateTime.now());
        return evidenciaRepository.save(ev);
    }

    // Notas de Marketing
    public List<NotaMarketing> listarNotas(Long opId) {
        return notaMarketingRepository.findByOportunidadIdOrderByFechaCreacionDesc(opId);
    }

    public NotaMarketing guardarNota(NotaMarketing nota) {
        if (nota.getFechaCreacion() == null) nota.setFechaCreacion(LocalDateTime.now());
        return notaMarketingRepository.save(nota);
    }

    // Resultado de Activación
    public ResultadoActivacion obtenerResultado(Long opId) {
        return resultadoRepository.findByOportunidadId(opId).orElse(null);
    }

    public ResultadoActivacion guardarResultado(ResultadoActivacion res) {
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

    public Organizacion actualizarOrganizacion(Long id, Organizacion datos) {
        Organizacion existente = organizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organización no encontrada"));
        existente.setNombre(datos.getNombre());
        existente.setTipo(datos.getTipo());
        existente.setRubro(datos.getRubro());
        existente.setComuna(datos.getComuna());
        return organizacionRepository.save(existente);
    }

    public void eliminarOrganizacion(Long id) {
        try {
            organizacionRepository.deleteById(id);
        } catch (Exception e) {
            throw new cl.duoc.gestionOportunidad.exception.BusinessException(
                    "Tiene oportunidades o contactos con historial asociado; no se puede eliminar."
            );
        }
    }

    public List<Contacto> listarTodosContactos() {
        return contactoRepository.findAll();
    }

    public Contacto actualizarContacto(Long id, Contacto datos) {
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

    public void eliminarContacto(Long id) {
        try {
            contactoRepository.deleteById(id);
        } catch (Exception e) {
            throw new cl.duoc.gestionOportunidad.exception.BusinessException(
                    "Este contacto figura en el historial de gestiones; no se puede eliminar."
            );
        }
    }

    public List<Seguimiento> listarTodosSeguimientos() {
        return seguimientoRepository.findAll();
    }

    public Seguimiento actualizarSeguimiento(Long id, Seguimiento datos) {
        Seguimiento existente = seguimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado"));
        existente.setTipoAccion(datos.getTipoAccion());
        existente.setResultado(datos.getResultado());
        existente.setProximaAccion(datos.getProximaAccion());
        existente.setFechaProximoSeguimiento(datos.getFechaProximoSeguimiento());
        existente.setObservaciones(datos.getObservaciones());
        return seguimientoRepository.save(existente);
    }

    public void eliminarEvidencia(Long id) {
        evidenciaRepository.deleteById(id);
    }


}

