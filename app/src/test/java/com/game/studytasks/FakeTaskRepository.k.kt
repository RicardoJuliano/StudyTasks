package com.game.studytasks

import com.game.studytasks.data.TaskRepository
import com.game.studytasks.data.toEntity
import com.game.studytasks.data.toTask
import com.game.studytasks.shared.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeTaskRepository(): TaskRepository {

    private val tasks = MutableStateFlow<List<Task>>
    var deveFalhar = false

    override suspend fun createTask(task: Task): Result<Task> {
        if (deveFalhar) return Result.failure(Exception("sem rede"))
        tasks.value = tasks.value + task
        return Result.success(task)
    }

    override suspend fun updateTask(id: String, task: Task): Result<Task> {
        if (deveFalhar) return Result.failure(Exception("sem rede"))
    }

    override suspend fun deleteTask(id: String): Result<Unit> {
        if (deveFalhar) return Result.failure(Exception("sem rede"))
    }

    override fun observeTask(): Flow<List<Task>> = tasks


    override suspend fun refreshTask(): Result<Unit> {
        if (deveFalhar) return Result.failure(Exception("sem rede"))
    }
}