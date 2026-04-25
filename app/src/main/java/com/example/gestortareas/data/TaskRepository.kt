package com.example.gestortareas.data

class TaskRepository(private val dataStore: DataStoreManager) {

    suspend fun getTareas(): List<Task> = dataStore.cargarTareas()

    suspend fun saveTareas(tareas: List<Task>) {
        dataStore.guardarTareas(tareas)
    }
}