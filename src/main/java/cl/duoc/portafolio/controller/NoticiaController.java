package cl.duoc.portafolio.controller;

import cl.duoc.portafolio.model.Noticia;
import cl.duoc.portafolio.service.NoticiaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/noticias")
@Tag(name = "Noticias", description = "CRUD de noticias (lectura pública, escritura solo ADMIN)")
public class NoticiaController {
    private final NoticiaService service;

    public NoticiaController(NoticiaService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "Listar noticias (opcional: ?categoria=Deportes)")
    public List<Noticia> listar(@RequestParam(required = false) String categoria) {
        return service.listar(categoria);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una noticia por id")
    public Noticia obtener(@PathVariable Long id) { return service.obtener(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear noticia (ADMIN)")
    public Noticia crear(@Valid @RequestBody Noticia n) { return service.crear(n); }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar noticia (ADMIN)")
    public Noticia actualizar(@PathVariable Long id, @Valid @RequestBody Noticia n) { return service.actualizar(id, n); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar noticia (ADMIN)")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
