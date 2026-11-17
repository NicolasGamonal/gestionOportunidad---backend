package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "contactos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del contacto es obligatorio")
    private String nombre;

    private String cargo;
    private String area; // RRHH, Marketing, Bienestar, Eventos, etc.

    @Email(message = "Correo inválido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    private String medioPreferente; // Correo, Teléfono, WhatsApp
    private String estado; // Activo, Pendiente, Contactado

    @Column(length = 1000)
    private String observaciones;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "organizacion_id", nullable = false)
    private Organizacion organizacion;
}
