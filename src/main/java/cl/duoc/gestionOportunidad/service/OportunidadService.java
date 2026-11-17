package cl.duoc.gestionOportunidad.service;

import cl.duoc.gestionOportunidad.dto.AsignarOportunidadRequestDTO;
import cl.duoc.gestionOportunidad.dto.DashboardResumenDTO;
import cl.duoc.gestionOportunidad.exception.BusinessException;
import cl.duoc.gestionOportunidad.model.Oportunidad;
import cl.duoc.gestionOportunidad.model.Usuario;
import cl.duoc.gestionOportunidad.repository.OportunidadRepository;
import cl.duoc.gestionOportunidad.repository.SeguimientoRepository;
import cl.duoc.gestionOportunidad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OportunidadService {

    private final OportunidadRepository oportunidadRepository;
    private final UsuarioRepository usuarioRepository;
    private final SeguimientoRepository seguimientoRepository;

    public List<Oportunidad> listar(Long usuarioId) {
        if (usuarioId == null) {
            return oportunidadRepository.findAll();
        }
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if ("SUPERVISOR".equalsIgnoreCase(usuario.getRol())) {
            return oportunidadRepository.findAll();
        }
        return oportunidadRepository.findByResponsableId(usuarioId);
    }

    public Oportunidad obtenerPorId(Long id) {
        return oportunidadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Oportunidad no encontrada con ID: " + id));
    }

    public Oportunidad crear(Oportunidad oportunidad) {
        if (oportunidad.getFechaDeteccion() == null) {
            oportunidad.setFechaDeteccion(LocalDate.now());
        }
        if (oportunidad.getEstado() == null || oportunidad.getEstado().isBlank()) {
            oportunidad.setEstado("Identificada");
        }
        return oportunidadRepository.save(oportunidad);
    }

    public Oportunidad actualizar(Long id, Oportunidad datos, Long usuarioId) {
        Oportunidad existente = obtenerPorId(id);
        Usuario actor = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario ejecutor no encontrado"));

        String nuevoEstado = datos.getEstado();
        boolean esEstadoFinal = "Confirmada".equalsIgnoreCase(nuevoEstado)
                || "Descartada".equalsIgnoreCase(nuevoEstado)
                || "PARTICIPACION_CONFIRMADA".equalsIgnoreCase(nuevoEstado)
                || "OPORTUNIDAD_DESCARTADA".equalsIgnoreCase(nuevoEstado);

        if (esEstadoFinal && !"SUPERVISOR".equalsIgnoreCase(actor.getRol())) {
            throw new BusinessException("Solo un SUPERVISOR puede confirmar o descartar definitivamente una oportunidad.");
        }

        existente.setNombre(datos.getNombre());
        existente.setTipo(datos.getTipo());
        existente.setDescripcion(datos.getDescripcion());
        existente.setFechaEvento(datos.getFechaEvento());
        existente.setHorarioEvento(datos.getHorarioEvento());
        existente.setDireccion(datos.getDireccion());
        existente.setComuna(datos.getComuna());
        existente.setRegion(datos.getRegion());
        existente.setPublicoObjetivo(datos.getPublicoObjetivo());
        existente.setPublicoEsperado(datos.getPublicoEsperado());
        existente.setCostoReferencial(datos.getCostoReferencial());
        existente.setPrioridad(datos.getPrioridad());
        existente.setPotencialComercial(datos.getPotencialComercial());
        existente.setEstado(nuevoEstado);
        existente.setCondicionesParticipacion(datos.getCondicionesParticipacion());
        existente.setObservaciones(datos.getObservaciones());

        if (datos.getOrganizacion() != null) {
            existente.setOrganizacion(datos.getOrganizacion());
        }
        if (datos.getResponsable() != null) {
            existente.setResponsable(datos.getResponsable());
        }

        return oportunidadRepository.save(existente);
    }

    public Oportunidad reasignar(Long id, AsignarOportunidadRequestDTO request, Long supervisorId) {
        Usuario supervisor = usuarioRepository.findById(supervisorId)
                .orElseThrow(() -> new RuntimeException("Supervisor no encontrado"));

        if (!"SUPERVISOR".equalsIgnoreCase(supervisor.getRol())) {
            throw new BusinessException("Acción denegada: únicamente el SUPERVISOR puede asignar responsables.");
        }

        Oportunidad oportunidad = obtenerPorId(id);
        Usuario nuevoResponsable = usuarioRepository.findById(request.getNuevoResponsableId())
                .orElseThrow(() -> new RuntimeException("Nuevo ejecutivo responsable no encontrado"));

        oportunidad.setResponsable(nuevoResponsable);
        if (request.getNuevaPrioridad() != null && !request.getNuevaPrioridad().isBlank()) {
            oportunidad.setPrioridad(request.getNuevaPrioridad());
        }
        return oportunidadRepository.save(oportunidad);
    }

    public DashboardResumenDTO obtenerResumenDashboard(Long usuarioId) {
        List<Oportunidad> lista = listar(usuarioId);
        LocalDate hoy = LocalDate.now();
        LocalDate en15Dias = hoy.plusDays(15);

        long confirmadas = lista.stream()
                .filter(o -> "Confirmada".equalsIgnoreCase(o.getEstado())
                        || "PARTICIPACION_CONFIRMADA".equalsIgnoreCase(o.getEstado()))
                .count();

        long pendientes = lista.stream()
                .filter(o -> !"Confirmada".equalsIgnoreCase(o.getEstado())
                        && !"Descartada".equalsIgnoreCase(o.getEstado())
                        && !"PARTICIPACION_CONFIRMADA".equalsIgnoreCase(o.getEstado())
                        && !"OPORTUNIDAD_DESCARTADA".equalsIgnoreCase(o.getEstado()))
                .count();

        List<Oportunidad> proximos = lista.stream()
                .filter(o -> o.getFechaEvento() != null
                        && !o.getFechaEvento().isBefore(hoy)
                        && !o.getFechaEvento().isAfter(en15Dias))
                .toList();

        return DashboardResumenDTO.builder()
                .totalOportunidades(lista.size())
                .pendientes(pendientes)
                .confirmadas(confirmadas)
                .eventosProximos(proximos)
                .seguimientosAtrasados(seguimientoRepository.findByFechaProximoSeguimientoBefore(hoy))
                .build();
    }

    public void eliminar(Long id) {
        oportunidadRepository.deleteById(id);
    }
}
