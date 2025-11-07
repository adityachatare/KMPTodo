package com.adityachatare.kmptodo.repository

import com.adityachatare.kmptodo.model.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoRepository {
    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos.asStateFlow()

    fun addTodo(title: String) {
        if(title.isBlank()){
            return

        }
        val newTodo = Todo(
            id = generateId(),
            title = title.trim()
        )

        _todos.value = _todos.value + newTodo

    }
    fun toggleTodo(id: String) {
        _todos.value = _todos.value.map { todo ->
            if (todo.id == id) {
                todo.copy(isCompleted = !todo.isCompleted)
            } else {
                todo
            }
        }
    }
    fun deleteTodo(id: String){
        _todos.value = _todos.value.filter{
            it.id != id
        }
    }
    private fun generateId(): String {
        return "todo_${System.currentTimeMillis()}_${(0..9999).random()}"
//        return "1010"
    }
}