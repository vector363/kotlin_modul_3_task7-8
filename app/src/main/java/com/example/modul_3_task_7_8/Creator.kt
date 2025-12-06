package com.example.modul_3_task_7_8

import android.content.Context
import com.example.modul_3_task_7_8.data.local.TodoJsonDataSource
import com.example.modul_3_task_7_8.data.repository.TodoRepositoryImpl
import com.example.modul_3_task_7_8.domain.repository.TodoRepository
import com.example.modul_3_task_7_8.presentation.viewmodel.TodoListViewModel

object Creator {

    fun createTodoJsonDataSource(context: Context): TodoJsonDataSource {
        return TodoJsonDataSource(context)
    }

    fun createTodoRepository(context: Context): TodoRepository {
        return TodoRepositoryImpl(createTodoJsonDataSource(context))
    }

    fun createTodoViewModel(context: Context): TodoListViewModel {
        return TodoListViewModel(createTodoRepository(context))
    }
}