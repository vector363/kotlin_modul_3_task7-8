package com.example.modul_3_task_7_8.domain.usecase

import com.example.modul_3_task_7_8.domain.repository.TodoRepository
import javax.inject.Inject

class ToggleTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}