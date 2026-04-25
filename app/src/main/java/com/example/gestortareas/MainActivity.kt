package com.example.gestortareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.gestortareas.data.*
import com.example.gestortareas.ui.AppTareas
import com.example.gestortareas.ui.theme.AppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dataStoreManager = DataStoreManager(this)
        val repository = TaskRepository(dataStoreManager)

        setContent {
            var darkTheme by remember { mutableStateOf(false) }
            val scope = rememberCoroutineScope()

            LaunchedEffect(Unit) {
                darkTheme = dataStoreManager.cargarTemaOscuro()
            }

            AppTheme(darkTheme = darkTheme) {
                AppTareas(
                    repository = repository,
                    onToggleTheme = {
                        darkTheme = !darkTheme

                        scope.launch {
                            dataStoreManager.guardarTemaOscuro(darkTheme)
                        }
                    },
                    isDarkTheme = darkTheme
                )
            }
        }
    }
}