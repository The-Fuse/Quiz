package com.example.quiz.data.datasource

import com.example.quiz.data.model.Question
import com.example.quiz.data.model.Result
import com.example.quiz.network.QuizApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuizRemoteDataSource @Inject constructor(
    private val apiService: QuizApiService
) {
    suspend fun getQuestions(): Result<List<Question>> = withContext(Dispatchers.IO) {
        try {
            val questions = apiService.getQuestions()
            Result.Success(questions)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}