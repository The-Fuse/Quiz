package com.example.quiz.network

import android.util.Log
import com.example.quiz.data.model.Question
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

interface QuizApiService {
    suspend fun getQuestions(): List<Question>
}

class QuizApiServiceImpl(
    private val httpClient: HttpClient
) : QuizApiService {
    
    companion object {
        private const val BASE_URL = "https://gist.githubusercontent.com/dr-samrat/53846277a8fcb034e482906ccc0d12b2/raw"
    }
    
    override suspend fun getQuestions(): List<Question> {
        val response: HttpResponse = httpClient.get(BASE_URL) {
            headers {
                append("Accept", "application/json")
                append("Content-Type", "application/json")
            }
        }
        
        if (response.status.isSuccess()) {
            val contentType = response.contentType()
            if (contentType?.match(ContentType.Application.Json) == true || 
                contentType?.match(ContentType.Text.Plain) == true) {
                return response.body()
            } else {
                Log.d("ROHIT", "getQuestions: error is: $contentType")
                throw IllegalArgumentException("Expected JSON response but got: $contentType")
            }
        } else {
            throw Exception("HTTP ${response.status.value}: ${response.status.description}")
        }
    }
}