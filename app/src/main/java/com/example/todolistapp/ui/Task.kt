package com.example.todolistapp.ui

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val deadline: String,
    var isDone: Boolean = false
)
