package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "resultados_activacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultadoActivacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaRealizacion;
    private String estadoFinal;

    @Min(0)
    private Integer asistentesReales;

    @Min(0)
    private Integer contactosGenerados;

    @Min(0)
    private Integer personasInteresadas;

    @Min(0)
    private Integer inscripcionesLogradas;

    private String evaluacionGeneral; // EXCELENTE, BUENA, REGULAR, MALA

    @Column(length = 1000)
    private String observaciones;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "oportunidad_id", unique = true, nullable = false)
    private Oportunidad oportunidad;

    private Long usuarioId;
}
