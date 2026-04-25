package com.example.gestortareas.data

data class Task(
    val id: Int,
    val titulo: String,
    val completada: Boolean = false
)