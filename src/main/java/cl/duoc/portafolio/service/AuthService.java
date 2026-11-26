package cl.duoc.portafolio.service;

import cl.duoc.portafolio.dto.AuthResponse;
import cl.duoc.portafolio.dto.LoginRequest;
import cl.duoc.portafolio.dto.RegisterRequest;
import cl.duoc.portafolio.model.Rol;
import cl.duoc.portafolio.model.Usuario;
import cl.duoc.portafolio.repository.UsuarioRepository;
import cl.duoc.portafolio.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(UsuarioRepository usuarios, PasswordEncoder encoder, JwtService jwt) {
        this.usuarios = usuarios; this.encoder = encoder; this.jwt = jwt;
    }

    public AuthResponse login(LoginRequest req) {
        Usuario u = usuarios.findByUsername(req.username())
                .filter(x -> encoder.matches(req.password(), x.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos"));
        return new AuthResponse(jwt.generarToken(u.getUsername(), u.getRol().name()), u.getUsername(), u.getRol().name());
    }

    /** Regla de negocio: todo usuario que se registra desde la web recibe el rol USER. */
    public AuthResponse registrar(RegisterRequest req) {
        if (usuarios.existsByUsername(req.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El usuario ya existe");
        }
        Usuario u = usuarios.save(new Usuario(req.username(), encoder.encode(req.password()), Rol.USER));
        return new AuthResponse(jwt.generarToken(u.getUsername(), u.getRol().name()), u.getUsername(), u.getRol().name());
    }
}
