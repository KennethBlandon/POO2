package ni.edu.uam.API_EXAMEN.controladores;

import ni.edu.uam.API_EXAMEN.modelos.Autor;
import org.springframework.web.bind.annotation.*;
import ni.edu.uam.API_EXAMEN.servicios.AutorService;

import java.util.List;

@RestController
@RequestMapping("/api/autor")
public class AutorController {
    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }
    @GetMapping
    public List<Autor> getAllAutores(){
        return autorService.getAllAutores();
    }
    @GetMapping("/{id}")
    public Autor getAutorById(@PathVariable Long id){
        return autorService.getAutorById(id);
    }
    @PostMapping
    public Autor saveAutor(@RequestBody Autor autor){
        return autorService.saveAutor(autor);
    }

    @PutMapping("/{id}")
    public Autor updateAutor(@PathVariable Long id,@RequestBody Autor autor){
        return autorService.updateAutor(id, autor);
    }



    @DeleteMapping("/{id}")
    public void deleteAutor(@PathVariable Long id){
        autorService.deleteAutor(id);
    }

}
