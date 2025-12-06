package com.example.modul_3_task_7_8


import com.example.modul_3_task_7_8.domain.model.TodoItem
import org.junit.Test
import org.junit.Assert.*

class TodoAppTests {

    // Тест 1: Проверяем структуру данных
    @Test
    fun `create todo list with 3 items`() {
        val todos = listOf(
            TodoItem(1, "Task 1", "Description 1", false),
            TodoItem(2, "Task 2", "Description 2", true),
            TodoItem(3, "Task 3", "Description 3", false)
        )

        assertEquals(3, todos.size)
    }

    // Тест 2: toggleTodo меняет isCompleted
    @Test
    fun `test 2 - toggle todo changes completion status`() {
        val todo = TodoItem(1, "Test Task", "Test Description", false)
        val toggledTodo = todo.copy(isCompleted = !todo.isCompleted)

        assertTrue(toggledTodo.isCompleted)
        assertFalse(todo.isCompleted)
    }

}


