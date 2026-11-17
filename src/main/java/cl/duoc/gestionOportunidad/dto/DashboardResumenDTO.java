package cl.duoc.gestionOportunidad.dto;

import cl.duoc.gestionOportunidad.model.Oportunidad;
import cl.duoc.gestionOportunidad.model.Seguimiento;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class DashboardResumenDTO {
    private long totalOportunidades;
    private long pendientes;
    private long confirmadas;
    private List<Oportunidad> eventosProximos;
    private List<Seguimiento> seguimientosAtrasados;
}
