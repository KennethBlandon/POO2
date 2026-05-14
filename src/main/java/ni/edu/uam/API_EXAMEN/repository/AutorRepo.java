package ni.edu.uam.API_EXAMEN.repository;

import ni.edu.uam.API_EXAMEN.modelos.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepo extends JpaRepository<Autor,Long> {
}
