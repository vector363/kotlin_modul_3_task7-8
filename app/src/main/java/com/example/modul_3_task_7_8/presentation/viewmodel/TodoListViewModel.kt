package com.example.modul_3_task_7_8.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modul_3_task_7_8.domain.model.TodoItem
import com.example.modul_3_task_7_8.domain.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class TodoListViewModel(
    private val repository: TodoRepository
) : ViewModel() {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos: StateFlow<List<TodoItem>> = _todos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var isInitialLoad = true

    init {
        if (isInitialLoad) {
            loadTodos()
            isInitialLoad = false
        }
    }

    fun loadTodos() {
        if (_isLoading.value) {
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val todosList = repository.getTodos()
                _todos.value = todosList
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            try {
                repository.toggleTodo(id)
                _todos.value = _todos.value.map { todo ->
                    if (todo.id == id) {
                        todo.copy(isCompleted = !todo.isCompleted)
                    } else {
                        todo
                    }
                }
            } catch (e: Exception) {
                _error.value = "Ошибка обновления: ${e.message}"
            }
        }
    }

    fun refresh() {
        loadTodos()
    }
}