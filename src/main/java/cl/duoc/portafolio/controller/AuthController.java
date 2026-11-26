package cl.duoc.portafolio.controller;

import cl.duoc.portafolio.dto.AuthResponse;
import cl.duoc.portafolio.dto.LoginRequest;
import cl.duoc.portafolio.dto.RegisterRequest;
import cl.duoc.portafolio.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Login y registro con JWT")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) { this.service = service; }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener token JWT")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un usuario nuevo (rol USER)")
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return service.registrar(req);
    }
}
