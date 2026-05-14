package ni.edu.uam.API_EXAMEN.controladores;

import ni.edu.uam.API_EXAMEN.modelos.Libro;
import ni.edu.uam.API_EXAMEN.servicios.LibroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libro")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Obtener todos los libros
    @GetMapping
    public List<Libro> getAllLibros() {
        return libroService.getAllLibros();
    }

    // Obtener libro por ID
    @GetMapping("/{id}")
    public Libro getLibroById(@PathVariable Long id) {
        return libroService.getLibroById(id);
    }

    // Guardar libro (incluye autor)
    @PostMapping
    public Libro saveLibro(@RequestBody Libro libro) {
        return libroService.saveLibro(libro);
    }

    // Eliminar libro por ID
    @DeleteMapping("/{id}")
    public void deleteLibro(@PathVariable Long id) {
        libroService.deleteLibro(id);
    }
    // Actualizar libro por ID
    @PutMapping("/{id}")
    public Libro updateLibro(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.updateLibro(id, libro);
    }




}
