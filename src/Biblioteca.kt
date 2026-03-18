class Libro(
    val titulo: String,
    val autor: String,
    val añoPublicacion: Int
) {
    fun mostrarInformacion() {
        println("Título: $titulo, Autor: $autor, Año: $añoPublicacion")
    }
}
fun main() {
    val libro1 = Libro("Clean Code", "Robert C. Martin", 2008)
    val libro2 = Libro("Effective Java", "Joshua Bloch", 2018)
    val libro3 = Libro("Kotlin in Action", "Dmitry Jemerov y Svetlana Isakova", 2017)
    val libro4 = Libro("Design Patterns: Elements of Reusable Object-Oriented Software", "Erich Gamma et al.", 1994)

    // Mostrar información de cada libro
    libro1.mostrarInformacion()
    libro2.mostrarInformacion()
    libro3.mostrarInformacion()
    libro4.mostrarInformacion()
}