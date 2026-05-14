package servicios;

import modelos.Libro;
import repository.LibroRepo;

import java.util.List;

public class LibroService {
    private final LibroRepo libroRepo;

    public LibroService(LibroRepo libroRepo) {
        this.libroRepo = libroRepo;
    }

    public List<Libro> getAllLibros() {
        return libroRepo.findAll();
    }

    public Libro getLibroById(Long id) {
        return libroRepo.findById(id).orElse(null);
    }

    public Libro saveLibro(Libro libro) {
        return libroRepo.save(libro);
    }

    public void deleteLibro(Long id) {
        libroRepo.deleteById(id);
    }

}
