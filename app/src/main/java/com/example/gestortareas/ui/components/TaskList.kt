package com.example.gestortareas.ui.components

import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.Composable
import com.example.gestortareas.data.Task

@Composable
fun TaskList(
    tareas: List<Task>,
    onToggle: (Task) -> Unit,
    onDelete: (Task) -> Unit,
    onEdit: (Task) -> Unit
) {
    LazyColumn {
        items(tareas) { tarea ->
            TaskItem(
                tarea = tarea,
                onToggle = { onToggle(tarea) },
                onDelete = { onDelete(tarea) },
                onEdit = { onEdit(tarea) }
            )
        }
    }
}