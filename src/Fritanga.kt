
data class Pedido(
    val cliente: String,
    val platillo: String,
    val precio: Double
)

fun main() {

    val pedido1 = Pedido("Kenneth", "Nacatamal", 80.0)
    val pedido2 = Pedido("Juan", "Quesillo", 50.0)
    val pedido3 = Pedido("Ramon", "Vigorón", 70.0)


    println("El cliente ${pedido1.cliente} pidio ${pedido1.platillo} costo total ${pedido1.precio}")
    println("El cliente ${pedido2.cliente} pidio ${pedido2.platillo} costo total ${pedido2.precio}")
    println("El cliente ${pedido3.cliente} pidio ${pedido3.platillo} costo total ${pedido3.precio}")

}