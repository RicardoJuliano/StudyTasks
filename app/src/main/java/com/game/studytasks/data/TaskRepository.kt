package com.game.studytasks.data

import com.game.studytasks.shared.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface TaskRepository {
    suspend fun createTask(task: Task): Result<Task>
    suspend fun updateTask(id: String, task: Task): Result<Task>
    suspend fun deleteTask(id: String): Result<Unit>
    fun observeTask(): Flow<List<Task>>
    suspend fun refreshTask(): Result<Unit>

}

class TaskRepositoryImpl(private val dao: TaskDao) : TaskRepository {

    private val api = TaskRetrofitClient.taskApiService


    override suspend fun createTask(task: Task): Result<Task> {
        return try {
            val response = api.createTask(task)
            dao.insertAll(listOf(response.toEntity()))
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTask(id: String, task: Task): Result<Task> {
        return try {
            val response = api.updateTask(id, task)
            dao.insertAll(listOf(response.toEntity()))
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(id: String): Result<Unit> {
        return try {
            val response = api.deleteTask(id)
            dao.delete(id)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeTask(): Flow<List<Task>> {
        return dao.getAll().map { entities -> entities.map { it.toTask() } }
    }

    override suspend fun refreshTask(): Result<Unit> {
        return try {
            val response = api.getTask()
            dao.insertAll(response.map { it.toEntity() })
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}