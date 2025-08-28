package com.example.quiz.data.repository

import com.example.quiz.data.model.Question
import com.example.quiz.data.model.Result
import com.example.quiz.data.datasource.QuizRemoteDataSource
import javax.inject.Inject
import javax.inject.Singleton

interface QuizRepository {
    suspend fun getQuestions(): Result<List<Question>>
}

@Singleton
class QuizRepositoryImpl @Inject constructor(
    private val remoteDataSource: QuizRemoteDataSource
) : QuizRepository {
    
    override suspend fun getQuestions(): Result<List<Question>> {
        return remoteDataSource.getQuestions()
    }
}