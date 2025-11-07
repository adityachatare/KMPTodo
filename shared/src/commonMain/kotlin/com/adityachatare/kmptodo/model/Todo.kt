package com.adityachatare.kmptodo.model

data class Todo(
    val id: String,
    val title: String,
    val isCompleted: Boolean = false
)
