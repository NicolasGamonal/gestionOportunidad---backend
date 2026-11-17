package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "oportunidades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Oportunidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la oportunidad es obligatorio")
    private String nombre;

    @NotBlank(message = "El tipo de evento es obligatorio")
    private String tipo; // Feria empresarial, Actividad municipal, etc.

    @Column(length = 1000)
    private String descripcion;

    private String fuenteInformacion;
    private LocalDate fechaDeteccion;
    private LocalDate fechaEvento;
    private String horarioEvento;

    private String direccion;
    private String comuna;
    private String region;

    private String publicoObjetivo;

    @Min(value = 0, message = "El público esperado no puede ser negativo")
    private Integer publicoEsperado;

    @Min(value = 0, message = "El costo referencial no puede ser negativo")
    private Double costoReferencial;

    @NotBlank(message = "La prioridad es obligatoria")
    private String prioridad; // ALTA, MEDIA, BAJA

    private String potencialComercial; // ALTO, MEDIO, BAJO

    @NotBlank(message = "El estado es obligatorio")
    private String estado; // EVENTO_IDENTIFICADO, CONTACTO_PENDIENTE, PROPUESTA_ENVIADA, PARTICIPACION_CONFIRMADA, OPORTUNIDAD_DESCARTADA, etc.

    @Column(length = 1000)
    private String condicionesParticipacion;

    @Column(length = 1000)
    private String observaciones;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "organizacion_id", nullable = false)
    private Organizacion organizacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "responsable_id", nullable = false)
    private Usuario responsable;

    private LocalDate fechaTermino;
    private String afinidad;
    private String requisitos;
    private Integer espaciosDisponibles;

}