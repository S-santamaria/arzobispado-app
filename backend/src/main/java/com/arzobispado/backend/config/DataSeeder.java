package com.arzobispado.backend.config;

import com.arzobispado.backend.model.*;
import com.arzobispado.backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Carga datos ficticios al levantar el backend (mismos 3 usuarios de prueba
 * que en la app Android, para poder probar el flujo completo end-to-end).
 * El caso exige que todos los datos sean ficticios y creados por el equipo.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final RecintoRepository recintoRepository;
    private final EventoRepository eventoRepository;
    private final GuiaRepository guiaRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UsuarioRepository usuarioRepository,
                       RecintoRepository recintoRepository,
                       EventoRepository eventoRepository,
                       GuiaRepository guiaRepository,
                       PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.recintoRepository = recintoRepository;
        this.eventoRepository = eventoRepository;
        this.guiaRepository = guiaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Recinto catedral = null;

        if (recintoRepository.count() == 0) {
            catedral = new Recinto();
            catedral.setNombre("Catedral Metropolitana de Santiago");
            catedral.setDireccion("Plaza de Armas s/n");
            catedral.setComuna("Santiago Centro");
            catedral.setLatitud(-33.4378);
            catedral.setLongitud(-70.6504);
            catedral.setHorarioApertura("09:00");
            catedral.setHorarioCierre("19:00");
            catedral.setDescripcionHistorica("Templo principal de la Arquidiócesis de Santiago, de estilo neoclásico.");
            catedral.setEstado(EstadoRecinto.ABIERTO);

            Recinto sanFrancisco = new Recinto();
            sanFrancisco.setNombre("Iglesia San Francisco");
            sanFrancisco.setDireccion("Av. Libertador Bernardo O'Higgins 834");
            sanFrancisco.setComuna("Santiago Centro");
            sanFrancisco.setLatitud(-33.4423);
            sanFrancisco.setLongitud(-70.6498);
            sanFrancisco.setHorarioApertura("10:00");
            sanFrancisco.setHorarioCierre("18:00");
            sanFrancisco.setDescripcionHistorica("La construcción religiosa más antigua de Santiago en pie.");
            sanFrancisco.setEstado(EstadoRecinto.ABIERTO);

            Recinto santoDomingo = new Recinto();
            santoDomingo.setNombre("Iglesia de Santo Domingo");
            santoDomingo.setDireccion("Santo Domingo 961");
            santoDomingo.setComuna("Santiago Centro");
            santoDomingo.setLatitud(-33.4349);
            santoDomingo.setLongitud(-70.6544);
            santoDomingo.setHorarioApertura("09:30");
            santoDomingo.setHorarioCierre("13:00");
            santoDomingo.setDescripcionHistorica("Templo colonial reconstruido en el siglo XIX tras un incendio.");
            santoDomingo.setEstado(EstadoRecinto.CERRADO);

            catedral = recintoRepository.save(catedral);
            sanFrancisco = recintoRepository.save(sanFrancisco);
            recintoRepository.save(santoDomingo);

            Evento concierto = new Evento();
            concierto.setRecinto(catedral);
            concierto.setTitulo("Concierto de música sacra");
            concierto.setDescripcion("Presentación del coro de la Catedral.");
            concierto.setFecha(LocalDate.of(2026, 11, 2));
            concierto.setTipo("Concierto");

            Evento exposicion = new Evento();
            exposicion.setRecinto(sanFrancisco);
            exposicion.setTitulo("Exposición patrimonial");
            exposicion.setDescripcion("Muestra fotográfica sobre la historia de la orden franciscana.");
            exposicion.setFecha(LocalDate.of(2026, 11, 10));
            exposicion.setTipo("Exposición");

            eventoRepository.save(concierto);
            eventoRepository.save(exposicion);
        }

        if (!usuarioRepository.existsByCorreo("turista@arzobispado.cl")) {
            Usuario turista = new Usuario();
            turista.setNombreCompleto("María Torres");
            turista.setCorreo("turista@arzobispado.cl");
            turista.setContrasena(passwordEncoder.encode("123456"));
            turista.setRol(RolUsuario.TURISTA);
            usuarioRepository.save(turista);
        }

        if (!usuarioRepository.existsByCorreo("colegio@arzobispado.cl")) {
            Usuario colegio = new Usuario();
            colegio.setNombreCompleto("Colegio San Ignacio");
            colegio.setCorreo("colegio@arzobispado.cl");
            colegio.setContrasena(passwordEncoder.encode("123456"));
            colegio.setRol(RolUsuario.COLEGIO);
            usuarioRepository.save(colegio);
        }

        if (!usuarioRepository.existsByCorreo("encargado@arzobispado.cl")) {
            Usuario encargado = new Usuario();
            encargado.setNombreCompleto("Juan Pérez");
            encargado.setCorreo("encargado@arzobispado.cl");
            encargado.setContrasena(passwordEncoder.encode("123456"));
            encargado.setRol(RolUsuario.ENCARGADO);
            if (catedral != null) {
                encargado.setRecintoAsignado(catedral);
            } else {
                recintoRepository.findAll().stream().findFirst().ifPresent(encargado::setRecintoAsignado);
            }
            usuarioRepository.save(encargado);
        }

        if (guiaRepository.count() == 0) {
            Guia guia1 = new Guia();
            guia1.setNombreCompleto("Pedro Soto");
            guia1.setTelefono("+56912345678");
            guia1.setDisponible(true);

            Guia guia2 = new Guia();
            guia2.setNombreCompleto("Ana Rivas");
            guia2.setTelefono("+56987654321");
            guia2.setDisponible(true);

            guiaRepository.save(guia1);
            guiaRepository.save(guia2);
        }
    }
}
