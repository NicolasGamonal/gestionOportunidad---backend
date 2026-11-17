package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "seguimientos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El tipo de acción es obligatorio")
    private String tipoAccion; // Llamada, Reunión, Envío de propuesta, etc.

    private LocalDateTime fechaHora;

    @NotBlank(message = "El resultado es obligatorio")
    private String resultado;

    private String proximaAccion;
    private LocalDate fechaProximoSeguimiento;

    @Column(length = 1000)
    private String observaciones;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "oportunidad_id", nullable = false)
    private Oportunidad oportunidad;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}
