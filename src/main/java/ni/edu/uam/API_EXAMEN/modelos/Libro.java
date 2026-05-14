package ni.edu.uam.API_EXAMEN.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "libros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_libro")
    private Long idLibro;
    @Column(name = "titulo_libro")
    private String tituloLibro;
    @ManyToOne
    @JoinColumn(name = "id_autores", nullable = false) // llave foránea hacia Autor
    private Autor autor;
    @Column(name = "precio_libro",nullable = false)
    private Double precio;

}
