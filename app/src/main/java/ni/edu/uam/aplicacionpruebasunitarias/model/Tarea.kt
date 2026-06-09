package ni.edu.uam.aplicacionpruebasunitarias.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Tarea {
    var id: Int = 0
    var titulo: String = ""
    var descripcion: String = ""
    var estado by mutableStateOf(false )

    constructor()

    constructor(id: Int, titulo: String, descripcion: String, completada: Boolean) {
        this.id = id
        this.titulo = titulo
        this.descripcion = descripcion
        this.estado = completada // Por defecto, la tarea no está completada
    }
}