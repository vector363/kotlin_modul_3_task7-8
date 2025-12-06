package com.example.modul_3_task_7_8.domain.repository

import com.example.modul_3_task_7_8.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}