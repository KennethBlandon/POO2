package ni.edu.uam.API_EXAMEN.servicios;

import ni.edu.uam.API_EXAMEN.modelos.Autor;
import ni.edu.uam.API_EXAMEN.repository.AutorRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepo autorRepo;
    public AutorService(AutorRepo autorRepo) {
        this.autorRepo = autorRepo;
    }
    public List<Autor> getAllAutores() {
        return autorRepo.findAll();
    }
    public Autor getAutorById(Long id) {
        return autorRepo.findById(id).orElse(null);
    }
    public Autor saveAutor(Autor autor){
        return autorRepo.save(autor);
    }

    public Autor updateAutor(Long id, Autor autor) {
        Autor autorExistente = autorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));


        if (autor.getNombre() != null) {
            autorExistente.setNombre(autor.getNombre());
        }
        if (autor.getApellido() != null) {
            autorExistente.setApellido(autor.getApellido());
        }
        if (autor.getEdad() != null) {
            autorExistente.setEdad(autor.getEdad());
        }


        return autorRepo.save(autorExistente);
    }

    public void deleteAutor(Long id){
        autorRepo.deleteById(id);
    }

}
