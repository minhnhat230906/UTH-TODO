
package com.example.uthtodo.data.model

data class Task(
    val id: Int,
    val title: String,
    val note: String = "",
    val category: String,
    val date: String,
    val time: String,
    val priority: String,
    val remind: Boolean,
    val done: Boolean,
    val subtasks: List<Subtask> = emptyList()
)

data class Subtask(
    val id: Int,
    val title: String,
    val done: Boolean
)
