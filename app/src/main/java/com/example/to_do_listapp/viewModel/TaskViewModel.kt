package com.example.to_do_listapp.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.to_do_listapp.dataModel.Task

class TaskViewModel : ViewModel() {
    private var taskIdCounter = 0
    var tasks = mutableStateListOf<Task>()
        private set

    fun addTask(title: String) {
        if (title.isNotBlank()) {
            tasks.add(Task(taskIdCounter++, title))
        }
    }

    fun deleteTask(task: Task) {
        tasks.remove(task)
    }

    fun updateTask(task: Task, newTitle: String) {
        val index = tasks.indexOf(task)
        if (index != -1) {
            tasks[index] = task.copy(title = newTitle)
        }
    }

    fun toggleTaskDone(task: Task) {
        val index = tasks.indexOf(task)
        if (index != -1) {
            tasks[index] = task.copy(isDone = !task.isDone)
        }
    }
}