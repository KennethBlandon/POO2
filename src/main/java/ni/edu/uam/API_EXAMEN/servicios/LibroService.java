package ni.edu.uam.API_EXAMEN.servicios;

import ni.edu.uam.API_EXAMEN.modelos.Autor;
import ni.edu.uam.API_EXAMEN.modelos.Libro;
import ni.edu.uam.API_EXAMEN.repository.AutorRepo;
import ni.edu.uam.API_EXAMEN.repository.LibroRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {
    private final LibroRepo libroRepo;
    private final AutorRepo autorRepo;

    public LibroService(LibroRepo libroRepo, AutorRepo autorRepo) {
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
    }

    public List<Libro> getAllLibros() {
        return libroRepo.findAll();
    }

    public Libro getLibroById(Long id) {
        return libroRepo.findById(id).orElse(null);
    }

    public Libro saveLibro(Libro libro) {
        if (libro.getAutor() == null || libro.getAutor().getIdAutor() == null) {
            throw new RuntimeException("Debe especificar un autor válido con idAutor");
        }

        Autor autor = autorRepo.findById(libro.getAutor().getIdAutor())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        libro.setAutor(autor); // reemplaza el transient por el persistido
        return libroRepo.save(libro);
    }

    public void deleteLibro(Long id) {
        libroRepo.deleteById(id);
    }
    public Libro updateLibro(Long id, Libro libro) {
        Libro libroExistente = libroRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));


        if (libro.getAutor() == null || libro.getAutor().getIdAutor() == null) {
            throw new RuntimeException("Debe especificar un autor válido con idAutor");
        }


        Autor autor = autorRepo.findById(libro.getAutor().getIdAutor())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));


        libroExistente.setTituloLibro(libro.getTituloLibro());
        libroExistente.setPrecio(libro.getPrecio());
        libroExistente.setAutor(autor);


        return libroRepo.save(libroExistente);
    }


}

