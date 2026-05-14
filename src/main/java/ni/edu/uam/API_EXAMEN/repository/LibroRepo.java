package ni.edu.uam.API_EXAMEN.repository;

import ni.edu.uam.API_EXAMEN.modelos.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepo extends JpaRepository<Libro,Long> {
}
