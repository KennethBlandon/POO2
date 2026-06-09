package ni.edu.uam.aplicacionpruebasunitarias.controller

import androidx.compose.runtime.mutableStateListOf
import ni.edu.uam.aplicacionpruebasunitarias.model.Tarea

class TareaController {

    // Lista para almacenar las tareas
    private val listaTareas = mutableStateListOf<Tarea>()

    fun crearTarea(titulo: String, descripcion: String): Tarea {
        val nuevaTarea = Tarea()
        nuevaTarea.titulo = titulo
        nuevaTarea.descripcion = descripcion
        nuevaTarea.estado = false // Por defecto, la tarea no está completada

        // Agregar la tarea a la lista
        listaTareas.add(nuevaTarea)

        return nuevaTarea
    }

    fun completarTarea(tarea: Tarea) {
        tarea.estado = true
    }

    fun eliminarTarea(tarea: Tarea){
        listaTareas.remove(tarea)
    }

    fun obtenerTareas(): List<Tarea> {
        return listaTareas
    }
    fun contarPendientes(): Int {
        return listaTareas.count { !it.estado }
    }

    fun contarCompletadas(): Int {
        return listaTareas.count { it.estado }
    }

}
