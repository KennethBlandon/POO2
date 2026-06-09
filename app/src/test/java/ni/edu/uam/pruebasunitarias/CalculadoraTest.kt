package ni.edu.uam.pruebasunitarias

import junit.framework.TestCase.assertEquals
import ni.edu.uam.pruebasunitarias.model.Calculadora
import org.junit.Test

class CalculadoraTest {

    @Test
    fun verificarSuma() {
        val calculadora = Calculadora()
        val resultado = calculadora.sumar(5, 3)
        assertEquals(8, resultado)
    }
}