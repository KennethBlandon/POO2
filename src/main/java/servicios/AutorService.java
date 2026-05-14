package servicios;

import modelos.Autor;
import repository.AutorRepo;

import java.util.List;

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
    public void deleteAutor(Long id){
        autorRepo.deleteById(id);
    }

}
