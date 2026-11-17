package cl.duoc.gestionOportunidad.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsignarOportunidadRequestDTO {
    @NotNull(message = "El ID del nuevo responsable es obligatorio")
    private Long nuevoResponsableId;
    private String nuevaPrioridad; // Opcional: ALTA, MEDIA, BAJA
}