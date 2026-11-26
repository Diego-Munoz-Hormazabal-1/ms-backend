package cl.duoc.portafolio.service;

import cl.duoc.portafolio.model.Noticia;
import cl.duoc.portafolio.repository.NoticiaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class NoticiaService {
    private final NoticiaRepository repo;

    public NoticiaService(NoticiaRepository repo) { this.repo = repo; }

    public List<Noticia> listar(String categoria) {
        return (categoria == null || categoria.isBlank())
                ? repo.findAllByOrderByFechaDescIdDesc()
                : repo.findByCategoriaIgnoreCaseOrderByFechaDesc(categoria);
    }

    public Noticia obtener(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Noticia no encontrada"));
    }

    public Noticia crear(Noticia n) {
        n.setId(null);
        n.setFecha(LocalDate.now()); // la fecha la define el servidor
        return repo.save(n);
    }

    public Noticia actualizar(Long id, Noticia datos) {
        Noticia n = obtener(id);
        n.setTitulo(datos.getTitulo());
        n.setContenido(datos.getContenido());
        n.setCategoria(datos.getCategoria());
        return repo.save(n);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }
}
