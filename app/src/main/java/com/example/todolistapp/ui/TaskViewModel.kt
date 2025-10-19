package com.example.todolistapp.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel


class TaskViewModel : ViewModel() {
    private val _tasks = mutableStateListOf<Task>()
    val tasks: List<Task> = _tasks

    // Tambah tugas baru
    fun addTask(title: String, description: String, deadline: String) {
        val newId = if (_tasks.isEmpty()) 1 else _tasks.last().id + 1
        _tasks.add(Task(newId, title, description, deadline, isDone = false))
    }

    // Ambil tugas berdasarkan ID
    fun getTaskById(id: Int): Task? {
        return _tasks.find { it.id == id }
    }

    // ✅ Tambahkan fungsi baru untuk update status checkbox
    fun toggleTaskDone(id: Int, isDone: Boolean) {
        val index = _tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            val updatedTask = _tasks[index].copy(isDone = isDone)
            _tasks[index] = updatedTask
        }
    }
}
