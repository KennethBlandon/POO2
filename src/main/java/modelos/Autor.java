package modelos;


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
    private Long IdAutor;
    @Column(name="nombre_autor",length=60,nullable = false)
    private String Nombre;
    @Column(name = "apellido_autor",length=60,nullable = false)
    private String Apellido;
    @Column(name = "edad_autor",nullable = false)
    private int edad;
}
