package cl.duoc.gestionOportunidad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "organizaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la organización es obligatorio")
    private String nombre;

    @NotBlank(message = "El tipo de organización es obligatorio")
    private String tipo; // Empresa, Municipalidad, Institución, etc.

    private String rubro;
    private String comuna;
    private String region;
    private String sitioWeb;
    private String publicoAsociado;

    @Column(length = 1000)
    private String observaciones;
}
