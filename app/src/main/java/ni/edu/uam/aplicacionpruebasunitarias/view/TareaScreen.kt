package ni.edu.uam.aplicacionpruebasunitarias.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ni.edu.uam.aplicacionpruebasunitarias.controller.TareaController
import ni.edu.uam.aplicacionpruebasunitarias.model.Tarea

@Composable
fun TareaScreen(controller: TareaController, paddingValues: PaddingValues) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Text("Mis Tareas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Nombre de la tarea
        Text("Nombre de la tarea", style = MaterialTheme.typography.titleSmall)
        TextField(
            value = titulo,
            onValueChange = { titulo = it },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("campoTitulo")
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Descripción
        Text("Descripción", style = MaterialTheme.typography.titleSmall)
        TextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("campoDescripcion")
        )

        Button(
            onClick = {
                if (titulo.isNotBlank() && descripcion.isNotBlank()) {
                    controller.crearTarea(titulo, descripcion)
                    titulo = ""
                    descripcion = ""
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Agregar Tarea")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección de pendientes
        Text("Tareas Pendientes (${controller.contarPendientes()})", style = MaterialTheme.typography.titleMedium)
        LazyColumn(modifier = Modifier.fillMaxWidth().height(200.dp)) {
            items(controller.obtenerTareas().filter { !it.estado }) { tarea ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(tarea.titulo, style = MaterialTheme.typography.titleLarge)
                        Text(tarea.descripcion, style = MaterialTheme.typography.bodyMedium)
                        Text("Pendiente")

                        Row {
                            Button(onClick = { controller.completarTarea(tarea) }) {
                                Text("Marcar completada")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { controller.eliminarTarea(tarea) }) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección de completadas
        Text("Tareas Completadas (${controller.contarCompletadas()})", style = MaterialTheme.typography.titleMedium)
        LazyColumn(modifier = Modifier.fillMaxWidth().height(200.dp)) {
            items(controller.obtenerTareas().filter { it.estado }) { tarea ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(tarea.titulo, style = MaterialTheme.typography.titleLarge)
                        Text(tarea.descripcion, style = MaterialTheme.typography.bodyMedium)
                        Text("Completada")

                        Row {
                            Button(onClick = { controller.eliminarTarea(tarea) }) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}

