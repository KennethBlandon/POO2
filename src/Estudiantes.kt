class Estudiante{
    var name:String = ""
    var carnet:Int = 0
    var degree: String = ""
    var year: Int = 0

    fun mostrarDatos(){
        println("$name con carnet $carnet, actualmente cursa $degree desde el año " +
                year)

    }
}




fun main(args: Array<String>) {
    val estudiante = Estudiante()
    estudiante.name = "Kenneth"
    estudiante.carnet = 24010094
    estudiante.degree = "Ingenieria en sistemas"
    estudiante.year = 2024
    estudiante.mostrarDatos()

    estudiante.name = "Juan"
    estudiante.carnet = 24010314
    estudiante.degree = "Ingenieria en sistemas"
    estudiante.year = 2024
    estudiante.mostrarDatos()

    estudiante.name = "Ramon"
    estudiante.carnet = 24013421
    estudiante.degree = "Ingenieria Industrial"
    estudiante.year = 2024
    estudiante.mostrarDatos()



}