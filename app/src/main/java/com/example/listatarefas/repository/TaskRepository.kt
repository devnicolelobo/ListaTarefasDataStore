package com.example.listatarefas.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.listatarefas.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tasks_store")

// Salva e recupera tarefas usando DataStore Preferences.
class TaskRepository(private val context: Context) {

    private val tasksKey = stringPreferencesKey("tasks")

    suspend fun addTask(task: Task) {
        val currentTasks = getTasksOnce()
        saveTasks(currentTasks + task)
    }

    suspend fun deleteTaskAt(index: Int) {
        val currentTasks = getTasksOnce().toMutableList()
        if (index !in currentTasks.indices) return
        currentTasks.removeAt(index)
        saveTasks(currentTasks)
    }

    fun getTasks(): Flow<List<Task>> {
        return context.dataStore.data.map { preferences ->
            val raw = preferences[tasksKey].orEmpty()
            stringToTasks(raw)
        }
    }

    suspend fun getTasksOnce(): List<Task> {
        val raw = context.dataStore.data.first()[tasksKey].orEmpty()
        return stringToTasks(raw)
    }

    private suspend fun saveTasks(tasks: List<Task>) {
        context.dataStore.edit { preferences ->
            preferences[tasksKey] = tasksToString(tasks)
        }
    }

    private fun tasksToString(tasks: List<Task>): String {
        // Formato: descricao|data|prioridade;descricao|data|prioridade
        return tasks.joinToString(";") { task ->
            listOf(task.description, task.date, task.priority).joinToString("|")
        }
    }

    private fun stringToTasks(raw: String): List<Task> {
        if (raw.isBlank()) return emptyList()

        return raw.split(";")
            .mapNotNull { entry ->
                val parts = entry.split("|")
                if (parts.size != 3) return@mapNotNull null
                Task(
                    description = parts[0],
                    date = parts[1],
                    priority = parts[2],
                )
            }
    }
}
