open class Persona(
    val nombre: String,
    val edad: Int
)
class Docente(
    nombre: String,
    edad: Int,
    val especialidad: String
) : Persona(nombre, edad)

class Alumno(
    nombre: String,
    edad: Int,
    val carrera: String
) : Persona(nombre, edad)

fun main() {
    val docente = Docente("Ana López", 40, "Matemáticas")
    val estudiante = Alumno("Carlos Pérez", 20, "Ingeniería en Sistemas")

    println("Docente: ${docente.nombre}, Edad: ${docente.edad}, Especialidad: ${docente.especialidad}")
    println("Estudiante: ${estudiante.nombre}, Edad: ${estudiante.edad}, Carrera: ${estudiante.carrera}")
}