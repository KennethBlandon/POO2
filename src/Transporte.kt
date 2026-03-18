
class transport {
    var numeroRuta: Int = 0
    val capacidad: Int = 27
    var conductor: String = ""

    fun iniciarRuta(){
        println("La ruta numero ${numeroRuta} ha iniciado su viaje, "+
        "su conductor: ${conductor}")
    }
}
fun main(args: Array<String>) {
    val ruta117 = transport()
    ruta117.numeroRuta = 117
    ruta117.conductor = "Kenneth"
    ruta117.iniciarRuta()

    val ruta119 = transport()
    ruta119.numeroRuta = 119
    ruta119.conductor = "Juan"
    ruta119.iniciarRuta()
}