package com.example.todolist.model

data class Task(
    val id: String = "",
    val name: String = "",
    val date: String = "",
    val done: Boolean = false
)
