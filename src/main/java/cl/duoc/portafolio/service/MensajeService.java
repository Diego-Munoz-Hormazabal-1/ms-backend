package cl.duoc.portafolio.service;

import cl.duoc.portafolio.model.Mensaje;
import cl.duoc.portafolio.repository.MensajeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class MensajeService {
    private final MensajeRepository repo;

    public MensajeService(MensajeRepository repo) { this.repo = repo; }

    public List<Mensaje> listar() { return repo.findAll(); }

    public Mensaje crear(Mensaje m) {
        m.setId(null);
        m.setFecha(LocalDate.now());
        return repo.save(m);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mensaje no encontrado");
        repo.deleteById(id);
    }
}
