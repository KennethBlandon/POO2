data class Pulperia (
    var name: String,
    var price: Double,
    var cantidad: Double


)

fun main(args: Array<String>) {
    val arroz = Pulperia("Arroz", 71.75,10.0)
    val frijoles = Pulperia("Frijoles", 68.2, 10.0)
    val azucar = Pulperia("Azucar", 35.0, 2.0)
    val aceites = Pulperia("Aceite", 108.76, 7.0)
    val jabon = Pulperia("Jabon", 161.51, 5.0)

    println("${arroz.name},Cantidad en kg: ${arroz.cantidad}, Precio del kg en cordobas: ${arroz.price}\n" +
            "Precio total ${arroz.price * arroz.cantidad}")
    println("${frijoles.name},Cantidad en kg: ${frijoles.cantidad}, Precio del kg en cordobas: ${frijoles.price}\n" +
            "Precio total ${frijoles.price * frijoles.cantidad}")
    println("${azucar.name},Cantidad en kg: ${azucar.cantidad}, Precio del kg en cordobas: ${azucar.price}\n" +
            "Precio total ${azucar.price * azucar.cantidad}")
    println("${aceites.name},Cantidad en lt: ${aceites.cantidad}, Precio del lt en cordobas: ${aceites.price}\n" +
            "Precio total ${aceites.price * aceites.cantidad}")
    println("${jabon.name},Cantidad: ${jabon.cantidad}, Precio por unidad: ${jabon.price}\n" +
            "Precio total ${jabon.price * jabon.cantidad}")

}