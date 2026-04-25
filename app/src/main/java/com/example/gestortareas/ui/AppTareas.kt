package com.example.gestortareas.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestortareas.data.Task
import com.example.gestortareas.data.TaskRepository
import com.example.gestortareas.ui.components.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode

enum class Filtro { TODAS, COMPLETADAS, PENDIENTES }

@Composable
fun AppTareas(
    repository: TaskRepository,
    onToggleTheme: () -> Unit,
    isDarkTheme: Boolean
) {
    var tareas by remember { mutableStateOf(listOf<Task>()) }
    var texto by remember { mutableStateOf("") }
    var contadorId by remember { mutableIntStateOf(0) }
    var tareaEditando by remember { mutableStateOf<Task?>(null) }
    var filtro by remember { mutableStateOf(Filtro.TODAS) }

    LaunchedEffect(Unit) {
        val tareasGuardadas = repository.getTareas()
        tareas = tareasGuardadas
        contadorId = if (tareasGuardadas.isEmpty()) 0 else tareasGuardadas.maxOf { it.id } + 1
    }

    LaunchedEffect(tareas) {
        repository.saveTareas(tareas)
    }


    val tareasFiltradas = tareas.filter {
        when (filtro) {
            Filtro.TODAS -> true
            Filtro.COMPLETADAS -> it.completada
            Filtro.PENDIENTES -> !it.completada
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Gestor de Tareas",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                IconButton(onClick = { onToggleTheme() }) {
                    Icon(
                        imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = "Cambiar tema"
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                valor = texto,
                onValorChange = { texto = it },
                label = "Nueva tarea",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            PrimaryButton(
                texto = if (tareaEditando != null) "Actualizar tarea" else "Agregar tarea",
                modifier = Modifier.fillMaxWidth()
            ) {
                if (texto.isNotBlank()) {

                    if (tareaEditando != null) {
                        tareas = tareas.map {
                            if (it.id == tareaEditando!!.id) {
                                it.copy(titulo = texto)
                            } else it
                        }
                        tareaEditando = null
                    } else {
                        tareas = tareas + Task(contadorId++, texto)
                    }

                    texto = ""
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PrimaryButton("Todas") { filtro = Filtro.TODAS }
                PrimaryButton("Completadas") { filtro = Filtro.COMPLETADAS }
                PrimaryButton("Pendiente") { filtro = Filtro.PENDIENTES }
            }

            Spacer(modifier = Modifier.height(12.dp))

            TaskList(
                tareas = tareasFiltradas,
                onToggle = { tarea ->
                    tareas = tareas.map {
                        if (it.id == tarea.id) {
                            it.copy(completada = !it.completada)
                        } else it
                    }
                },
                onDelete = { tarea ->
                    tareas = tareas.filter { it.id != tarea.id }
                },
                onEdit = { tarea ->
                    texto = tarea.titulo
                    tareaEditando = tarea
                }
            )
        }
    }
}