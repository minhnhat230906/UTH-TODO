
package com.example.uthtodo.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.uthtodo.data.model.Task
import com.example.uthtodo.data.repository.TaskRepository

class HomeViewModel(
    private val repository: TaskRepository = TaskRepository()
) : ViewModel() {

    var tasks by mutableStateOf<List<Task>>(emptyList())
        private set

    val completedCount: Int
        get() = tasks.count { it.done }

    val totalCount: Int
        get() = tasks.size

    val progress: Float
        get() = if (totalCount == 0) {
            0f
        } else {
            completedCount.toFloat() / totalCount.toFloat()
        }

    init {
        loadTasks()
    }

    fun loadTasks() {
        tasks = repository.getTasks()
    }

    fun toggleTask(taskId: Int) {
        tasks = tasks.map { task ->
            if (task.id == taskId) {
                task.copy(done = !task.done)
            } else {
                task
            }
        }
    }

    fun getTasksByCategory(category: String): List<Task> {
        return tasks.filter { task ->
            task.category == category
        }
    }

    fun getRemainingTasks(category: String): Int {
        return tasks.count { task ->
            task.category == category && !task.done
        }
    }
}
