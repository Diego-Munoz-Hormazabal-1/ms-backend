package cl.duoc.portafolio.repository;

import cl.duoc.portafolio.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
}
