package cl.duoc.portafolio.config;

import cl.duoc.portafolio.model.*;
import cl.duoc.portafolio.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;

/** Datos iniciales: usuarios admin/user y contenido de ejemplo (solo si las tablas están vacías). */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatos(UsuarioRepository usuarios, NoticiaRepository noticias,
                                  ProyectoRepository proyectos, PasswordEncoder encoder) {
        return args -> {
            if (usuarios.count() == 0) {
                usuarios.save(new Usuario("admin", encoder.encode("1234"), Rol.ADMIN));
                usuarios.save(new Usuario("user", encoder.encode("1234"), Rol.USER));
            }
            if (noticias.count() == 0) {
                noticias.save(noticia("Certificación en Frontend JS Completada", "Tecnología",
                    "He finalizado con éxito el módulo avanzado de desarrollo React y pruebas unitarias con Karma y Jasmine.",
                    LocalDate.of(2026, 10, 15)));
                noticias.save(noticia("Participación en Hackathon Duoc UC", "Cultura",
                    "Presentamos una solución de software responsivo orientada a la accesibilidad e integración continua.",
                    LocalDate.of(2026, 10, 2)));
            }
            if (proyectos.count() == 0) {
                Proyecto p = new Proyecto();
                p.setTitulo("Sistema de Gestión Académica");
                p.setDescripcion("Aplicación web completa para administración de notas y alumnos con React y Node.js.");
                p.setTecnologias(List.of("React", "Bootstrap", "Node.js", "Express"));
                p.setImagen("https://images.unsplash.com/photo-1517694712202-14dd9538aa97?q=80&w=500");
                p.setLink("https://github.com/pedrohacker20");
                proyectos.save(p);
            }
        };
    }

    private Noticia noticia(String titulo, String categoria, String contenido, LocalDate fecha) {
        Noticia n = new Noticia();
        n.setTitulo(titulo); n.setCategoria(categoria); n.setContenido(contenido); n.setFecha(fecha);
        return n;
    }
}
