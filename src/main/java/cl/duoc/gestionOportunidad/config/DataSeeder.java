package cl.duoc.gestionOportunidad.config;

import cl.duoc.gestionOportunidad.model.*;
import cl.duoc.gestionOportunidad.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final OrganizacionRepository organizacionRepository;
    private final ContactoRepository contactoRepository;
    private final OportunidadRepository oportunidadRepository;
    private final SeguimientoRepository seguimientoRepository;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            return; // Evita duplicar datos en reinicios posteriores
        }

        LocalDate hoy = LocalDate.now();

        // 1. USUARIOS (5 cuentas ficticias idénticas al frontend Android)
        Usuario ej1 = usuarioRepository.save(Usuario.builder()
                .nombre("Juan Pérez")
                .correo("ejecutivo1")
                .password("123456")
                .rol("EJECUTIVO")
                .area("Convenios Dentales")
                .sucursal("Zona Oriente")
                .activo(true)
                .build());

        Usuario ej2 = usuarioRepository.save(Usuario.builder()
                .nombre("María José")
                .correo("ejecutivo2")
                .password("123456")
                .rol("EJECUTIVO")
                .area("Convenios Automotrices")
                .sucursal("Zona Poniente")
                .activo(true)
                .build());

        Usuario ej3 = usuarioRepository.save(Usuario.builder()
                .nombre("Diego Silva")
                .correo("ejecutivo3")
                .password("123456")
                .rol("EJECUTIVO")
                .area("Convenios Veterinarios")
                .sucursal("Zona Sur")
                .activo(true)
                .build());

        Usuario sup = usuarioRepository.save(Usuario.builder()
                .nombre("Carlos Mendoza")
                .correo("supervisor1")
                .password("admin123")
                .rol("SUPERVISOR")
                .area("Gerencia Comercial")
                .sucursal("Región Metropolitana")
                .activo(true)
                .build());

        usuarioRepository.save(Usuario.builder()
                .nombre("Camila Rojas")
                .correo("marketing1")
                .password("marketing123")
                .rol("MARKETING")
                .area("Marketing y Comunicaciones")
                .sucursal("Región Metropolitana")
                .activo(true)
                .build());

        // 2. ORGANIZACIONES (5 entidades ficticias)
        Organizacion org1 = organizacionRepository.save(Organizacion.builder()
                .nombre("Municipalidad de Valle Verde")
                .tipo("Municipalidad")
                .rubro("Gobierno")
                .comuna("Providencia")
                .region("Metropolitana")
                .build());

        Organizacion org2 = organizacionRepository.save(Organizacion.builder()
                .nombre("Empresa Logística Andina SpA")
                .tipo("Empresa")
                .rubro("Logística")
                .comuna("Maipú")
                .region("Metropolitana")
                .build());

        Organizacion org3 = organizacionRepository.save(Organizacion.builder()
                .nombre("Colegio Los Aromos")
                .tipo("Institución privada")
                .rubro("Educación")
                .comuna("Las Condes")
                .region("Metropolitana")
                .build());

        Organizacion org4 = organizacionRepository.save(Organizacion.builder()
                .nombre("Clínica Dental Sonrisa")
                .tipo("Empresa")
                .rubro("Salud")
                .comuna("Ñuñoa")
                .region("Metropolitana")
                .build());

        Organizacion org5 = organizacionRepository.save(Organizacion.builder()
                .nombre("Cámara de Comercio de Antofagasta")
                .tipo("Asociación")
                .rubro("Comercio")
                .comuna("Antofagasta")
                .region("Antofagasta")
                .build());

        // 3. CONTACTOS (4 contactos ficticios; org5 queda sin contacto para alertas)
        contactoRepository.saveAll(List.of(
                Contacto.builder()
                        .nombre("Ana Rojas")
                        .cargo("Directora de Eventos")
                        .area("Comunicaciones")
                        .correo("ana.rojas@munivv.cl")
                        .telefono("+56912345678")
                        .medioPreferente("Correo")
                        .estado("Activo")
                        .organizacion(org1)
                        .build(),
                Contacto.builder()
                        .nombre("Pedro Fuentes")
                        .cargo("Gerente RRHH")
                        .area("Recursos Humanos")
                        .correo("pedro.fuentes@logandina.cl")
                        .telefono("+56987654321")
                        .medioPreferente("Teléfono")
                        .estado("Activo")
                        .organizacion(org2)
                        .build(),
                Contacto.builder()
                        .nombre("Lucía Vargas")
                        .cargo("Jefa de Administración")
                        .area("Administración")
                        .correo("lucia.vargas@colegioaromos.cl")
                        .telefono("+56955551234")
                        .medioPreferente("WhatsApp")
                        .estado("Activo")
                        .organizacion(org3)
                        .build(),
                Contacto.builder()
                        .nombre("Roberto Díaz")
                        .cargo("Director Comercial")
                        .area("Comercial")
                        .correo("roberto.diaz@clinicasonrisa.cl")
                        .telefono("+56944445678")
                        .medioPreferente("Presencial")
                        .estado("Activo")
                        .organizacion(org4)
                        .build()
        ));

        // 4. OPORTUNIDADES (7 oportunidades idénticas a Android)
        Oportunidad op1 = oportunidadRepository.save(Oportunidad.builder()
                .nombre("Feria del Emprendedor Valle Verde")
                .tipo("Actividad municipal")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(7))
                .fechaTermino(hoy.plusDays(9))
                .comuna("Providencia")
                .region("Metropolitana")
                .publicoEsperado(2500)
                .prioridad("Alta")
                .estado("Identificada")
                .costoReferencial(850000.0)
                .observaciones("Feria anual con alta concurrencia de familias")
                .descripcion("Feria comunal con más de 80 stands de emprendedores y servicios municipales")
                .fuenteInformacion("Sitio web de la municipalidad")
                .potencialComercial("Alto")
                .afinidad("Alta")
                .publicoObjetivo("Familias y adultos mayores")
                .condicionesParticipacion("Stand de 3x3 m con inscripción previa")
                .requisitos("Patente comercial al día")
                .espaciosDisponibles(6)
                .organizacion(org1)
                .responsable(ej1)
                .build());

        Oportunidad op2 = oportunidadRepository.save(Oportunidad.builder()
                .nombre("Jornada de Beneficios Andina")
                .tipo("Jornada de beneficios")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(14))
                .fechaTermino(hoy.plusDays(14))
                .comuna("Maipú")
                .region("Metropolitana")
                .publicoEsperado(800)
                .prioridad("Media")
                .estado("Contacto realizado")
                .costoReferencial(420000.0)
                .observaciones("Jornada interna para colaboradores")
                .descripcion("Jornada interna de beneficios para trabajadores de la empresa")
                .fuenteInformacion("Contacto directo (RR.HH.)")
                .potencialComercial("Medio")
                .afinidad("Media")
                .publicoObjetivo("Trabajadores y sus familias")
                .condicionesParticipacion("Mesa de atención durante la jornada")
                .requisitos("Coordinar ingreso con portería")
                .espaciosDisponibles(2)
                .organizacion(org2)
                .responsable(ej2)
                .build());

        oportunidadRepository.save(Oportunidad.builder()
                .nombre("Feria Institucional Los Aromos")
                .tipo("Feria institucional")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(30))
                .fechaTermino(hoy.plusDays(30))
                .comuna("Las Condes")
                .region("Metropolitana")
                .publicoEsperado(1200)
                .prioridad("Alta")
                .estado("Propuesta enviada")
                .costoReferencial(650000.0)
                .observaciones("Actividad anual de fin de semestre")
                .descripcion("Feria de fin de semestre abierta a apoderados")
                .fuenteInformacion("Redes sociales del colegio")
                .potencialComercial("Alto")
                .afinidad("Alta")
                .publicoObjetivo("Apoderados y docentes")
                .condicionesParticipacion("Cupos limitados, se asignan por orden de llegada")
                .requisitos("Carta de presentación de la agencia")
                .espaciosDisponibles(4)
                .organizacion(org3)
                .responsable(ej3)
                .build());

        oportunidadRepository.save(Oportunidad.builder()
                .nombre("Activación Dental Sonrisa")
                .tipo("Evento corporativo")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(14))
                .fechaTermino(hoy.plusDays(14))
                .comuna("Ñuñoa")
                .region("Metropolitana")
                .publicoEsperado(500)
                .prioridad("Baja")
                .estado("En espera de respuesta")
                .costoReferencial(300000.0)
                .observaciones("Activación en sucursal principal")
                .descripcion("Activación en la sucursal principal de la clínica")
                .fuenteInformacion("Referido por cliente")
                .potencialComercial("Bajo")
                .afinidad("Media")
                .publicoObjetivo("Pacientes de la clínica")
                .condicionesParticipacion("Uso del hall de entrada")
                .requisitos("Sin requisitos especiales")
                .espaciosDisponibles(1)
                .organizacion(org4)
                .responsable(ej1)
                .build());

        Oportunidad op5 = oportunidadRepository.save(Oportunidad.builder()
                .nombre("Feria Empresarial Maipú")
                .tipo("Feria empresarial")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(7))
                .fechaTermino(hoy.plusDays(7))
                .comuna("Maipú")
                .region("Metropolitana")
                .publicoEsperado(3000)
                .prioridad("Alta")
                .estado("Confirmada")
                .costoReferencial(1200000.0)
                .observaciones("Feria con stands de servicios")
                .descripcion("Feria empresarial con stands de servicios para trabajadores")
                .fuenteInformacion("Correo del organizador")
                .potencialComercial("Alto")
                .afinidad("Alta")
                .publicoObjetivo("Trabajadores de empresas de la zona")
                .condicionesParticipacion("Montaje desde las 7:00 hrs")
                .requisitos("Seguro de responsabilidad civil")
                .espaciosDisponibles(10)
                .organizacion(org2)
                .responsable(ej2)
                .build());

        oportunidadRepository.save(Oportunidad.builder()
                .nombre("Jornada Municipal Valle Verde")
                .tipo("Actividad municipal")
                .fechaDeteccion(hoy.minusDays(3))
                .fechaEvento(hoy.plusDays(30))
                .fechaTermino(hoy.plusDays(30))
                .comuna("Providencia")
                .region("Metropolitana")
                .publicoEsperado(1000)
                .prioridad("Media")
                .estado("Descartada")
                .costoReferencial(0.0)
                .observaciones("No hubo presupuesto disponible")
                .descripcion("Jornada municipal descartada por falta de presupuesto")
                .fuenteInformacion("Sitio web de la municipalidad")
                .potencialComercial("Bajo")
                .afinidad("Baja")
                .publicoObjetivo("Vecinos de la comuna")
                .espaciosDisponibles(0)
                .organizacion(org1)
                .responsable(ej3)
                .build());

        oportunidadRepository.save(Oportunidad.builder()
                .nombre("Expo Minera Antofagasta")
                .tipo("Feria empresarial")
                .fechaDeteccion(hoy.minusDays(1))
                .fechaEvento(hoy.plusDays(21))
                .fechaTermino(hoy.plusDays(23))
                .comuna("Antofagasta")
                .region("Antofagasta")
                .publicoEsperado(4000)
                .prioridad("Media")
                .estado("Identificada")
                .costoReferencial(950000.0)
                .observaciones("Aún no se ha contactado a la organizadora")
                .organizacion(org5)
                .responsable(ej1)
                .build());

        // 5. SEGUIMIENTOS DE EJEMPLO (1 pendiente, 1 atrasado y 1 cambio de estado)
        seguimientoRepository.saveAll(List.of(
                Seguimiento.builder()
                        .tipoAccion("Llamada")
                        .fechaHora(LocalDateTime.now().minusDays(2))
                        .resultado("Contacto inicial con Pedro Fuentes, interesado en propuesta")
                        .proximaAccion("Enviar propuesta formal de convenio")
                        .fechaProximoSeguimiento(hoy.plusDays(2))
                        .oportunidad(op2)
                        .usuario(ej2)
                        .build(),
                Seguimiento.builder()
                        .tipoAccion("Reunión")
                        .fechaHora(LocalDateTime.now().minusDays(3))
                        .resultado("Revisión de condiciones de stand")
                        .proximaAccion("Confirmar envío de seguro civil")
                        .fechaProximoSeguimiento(hoy.minusDays(1)) // Atrasado
                        .oportunidad(op5)
                        .usuario(ej2)
                        .build(),
                Seguimiento.builder()
                        .tipoAccion("Cambio de estado")
                        .fechaHora(LocalDateTime.now().minusDays(1))
                        .resultado("Propuesta enviada → Confirmada")
                        .proximaAccion("")
                        .fechaProximoSeguimiento(hoy)
                        .oportunidad(op5)
                        .usuario(sup)
                        .build()
        ));
    }
}