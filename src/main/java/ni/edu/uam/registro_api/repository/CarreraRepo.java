package ni.edu.uam.registro_api.repository;

import ni.edu.uam.registro_api.modelos.Carrera;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarreraRepo extends JpaRepository<Carrera, Long> {
}
