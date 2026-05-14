package ni.edu.uam.API_EXAMEN.modelos;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "autores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_autores")
    private Long idAutor;
    @Column(name="nombre_autor",length=60,nullable = false)
    private String nombre;
    @Column(name = "apellido_autor",length=60,nullable = false)
    private String apellido;
    @Column(name = "edad_autor",nullable = false)
    private Integer edad;
}
