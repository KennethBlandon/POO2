class taxis {
    var placa: String = ""
    var modelo: String = ""
    var conductor: String = ""

    fun iniciarRuta(){
        println("El taxi con placa numero ${placa} ha iniciado su viaje, "+
                "su conductor: ${conductor}")
    }
}
fun main(args: Array<String>) {
    val taxi1 = taxis()
    taxi1.placa = "M341-244"
    taxi1.conductor = "Kenneth"
    taxi1.modelo = "sedan Negro"
    taxi1.iniciarRuta()

    val taxi2 = taxis()
    taxi2.placa = "M341-123"
    taxi2.conductor = "Juan"
    taxi2.modelo = "sedan blanco"
    taxi2.iniciarRuta()

    val taxi3 = taxis()
    taxi3.placa = "M341-366"
    taxi3.conductor = "Salomon"
    taxi3.modelo = "sedan rojo"
    taxi3.iniciarRuta()
}