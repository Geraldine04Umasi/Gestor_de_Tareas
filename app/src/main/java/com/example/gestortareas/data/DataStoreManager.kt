package com.example.gestortareas.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.first

val Context.dataStore by preferencesDataStore(name = "tareas")

class DataStoreManager(private val context: Context) {

    private val KEY_TAREAS = stringPreferencesKey("tareas")
    private val KEY_TEMA_OSCURO = booleanPreferencesKey("tema_oscuro")

    suspend fun guardarTareas(tareas: List<Task>) {
        val json = Gson().toJson(tareas)
        context.dataStore.edit {
            it[KEY_TAREAS] = json
        }
    }

    suspend fun cargarTareas(): List<Task> {
        val prefs = context.dataStore.data.first()
        val json = prefs[KEY_TAREAS] ?: return emptyList()

        return Gson().fromJson(
            json,
            object : TypeToken<List<Task>>() {}.type
        )
    }

    suspend fun guardarTemaOscuro(valor: Boolean) {
        context.dataStore.edit {
            it[KEY_TEMA_OSCURO] = valor
        }
    }

    suspend fun cargarTemaOscuro(): Boolean {
        val prefs = context.dataStore.data.first()
        return prefs[KEY_TEMA_OSCURO] ?: false
    }
}