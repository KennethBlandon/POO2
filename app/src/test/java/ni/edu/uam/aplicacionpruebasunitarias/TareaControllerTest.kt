package ni.edu.uam.aplicacionpruebasunitarias

import org.junit.Assert.*
import org.junit.Test
import ni.edu.uam.aplicacionpruebasunitarias.controller.TareaController

class TareaControllerTest {

    @Test
    fun testEliminarTareaDeLaLista() {
        val controller = TareaController()
        val tarea = controller.crearTarea("Prueba", "Eliminar tarea")
        val tamañoAntes = controller.obtenerTareas().size

        controller.eliminarTarea(tarea)
        val tamañoDespues = controller.obtenerTareas().size

        assertEquals(tamañoAntes - 1, tamañoDespues)
    }

    @Test
    fun testEstadoPorDefectoEsFalse() {
        val controller = TareaController()
        val tarea = controller.crearTarea("Prueba", "Estado por defecto")

        assertFalse(tarea.estado) // debe ser false
    }

    @Test
    fun testCompletarTareaCambiaEstadoATrue() {
        val controller = TareaController()
        val tarea = controller.crearTarea("Prueba", "Completar tarea")

        controller.completarTarea(tarea)

        assertTrue(tarea.estado) // debe ser true
    }

    @Test
    fun testContarTareasPendientes() {
        val controller = TareaController()
        controller.crearTarea("Pendiente 1", "Desc 1")
        controller.crearTarea("Pendiente 2", "Desc 2")

        val pendientes = controller.contarPendientes()

        assertEquals(2, pendientes)
    }

    @Test
    fun testContarTareasCompletadas() {
        val controller = TareaController()
        val tarea1 = controller.crearTarea("Pendiente", "Desc")
        val tarea2 = controller.crearTarea("Completar", "Desc")

        controller.completarTarea(tarea2)

        val completadas = controller.contarCompletadas()

        assertEquals(1, completadas)
    }
}
