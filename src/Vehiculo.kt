interface Vehiculo {
    fun mover()
}
class Camion : Vehiculo {
    override fun mover() {
        println("El camión está transportando carga por la carretera.")
    }
}

class Motocicleta : Vehiculo {
    override fun mover() {
        println("La motocicleta se desplaza rápidamente entre el tráfico.")
    }
}
fun main() {
    val camion = Camion()
    val moto = Motocicleta()

    camion.mover()
    moto.mover()
}