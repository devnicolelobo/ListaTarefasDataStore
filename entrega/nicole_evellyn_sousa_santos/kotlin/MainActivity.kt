package com.example.listatarefas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.listatarefas.interfaces.TaskListScreen
import com.example.listatarefas.repository.TaskRepository

// Ponto de entrada do aplicativo.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = TaskRepository(applicationContext)

        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                TaskListScreen(
                    repository = repository,
                    modifier = Modifier.padding(innerPadding),
                )
            }
        }
    }
}
