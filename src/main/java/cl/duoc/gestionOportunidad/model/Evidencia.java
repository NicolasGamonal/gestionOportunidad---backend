package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evidencias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private LocalDateTime fechaCaptura;

    // Almacena la imagen codificada en Base64 o ruta local sincronizada
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String imagenBase64;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oportunidad_id", nullable = false)
    private Oportunidad oportunidad;
}
