package com.example.modul_3_task_7_8.data.repository


import com.example.modul_3_task_7_8.data.local.TodoJsonDataSource
import com.example.modul_3_task_7_8.data.model.TodoItemDto
import com.example.modul_3_task_7_8.domain.model.TodoItem
import com.example.modul_3_task_7_8.domain.repository.TodoRepository
import kotlinx.coroutines.delay

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem> = mutableListOf()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        cachedTodos = dataSource.getTodos().map { it.toTodoItem() }.toMutableList()
    }

    override suspend fun getTodos(): List<TodoItem> {
        delay(500)
        return cachedTodos
    }

    override suspend fun toggleTodo(id: Int) {
        delay(200)
        val index = cachedTodos.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = cachedTodos[index]
            cachedTodos[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    private fun TodoItemDto.toTodoItem(): TodoItem {
        return TodoItem(id, title, description, isCompleted)
    }
}