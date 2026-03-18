class CuentaBancaria(
    private var numeroCuenta: Int = 0,
    private var saldo: Double = 0.0
) {
    fun getAccountnumber(): Int {
        return numeroCuenta
    }

    fun getBalance(): Double {
        return saldo
    }

    fun depositar(monto: Double) {
        saldo += monto
    }

    fun retirar(monto: Double) {
        if (monto <= saldo) {
            saldo -= monto
        } else {
            println("Fondos insuficientes")
        }
    }
}


fun main(args: Array<String>) {
    val cuenta1 = CuentaBancaria(2345123, 0.0)

    println("Que necesita hacer?\n")
    println("1. Depositar\n2. Retirar\n3. Consultar su saldo")
    val entrada = readLine()!!.toIntOrNull()

    fun depositar() {
        println("Cuanto desea depositar a su cuenta?")
        val deposito = readLine()!!.toDoubleOrNull()
        if (deposito != null) {
            cuenta1.depositar(deposito)
            println("Nuevo saldo: ${cuenta1.getBalance()}")
        } else {
            println("Entrada inválida")
        }
    }

    fun retirar() {
        println("Cuanto desea retirar de su cuenta?")
        val retiro = readLine()!!.toDoubleOrNull()
        if (retiro != null) {
            cuenta1.retirar(retiro)
            println("Nuevo saldo: ${cuenta1.getBalance()}")
        } else {
            println("Entrada inválida")
        }
    }

    fun consultarSaldo() {
        println("Su saldo actual es: ${cuenta1.getBalance()}")
    }

    when (entrada) {
        1 -> depositar()
        2 -> retirar()
        3 -> consultarSaldo()
        else -> println("Seleccione un número válido")
    }
}