open class Empleado(private var name:String = "",private var salary:Double = 0.0 ) {
    fun getName(): String {
        return name
    }
    fun getSalary(): Double {
        return salary
    }
}
class Programador(name : String, salary: Double, var language: String ="") : Empleado(name,salary) {
    fun mostrar():String{
        return "Nombre del programador ${getName()}, salario: ${getSalary()}, lenguaje de programacion: $language"
    }
}
fun main (args: Array<String>) {
    val programador = Programador("Kenneth",3200.0,"Python")
    println(programador.mostrar())
}