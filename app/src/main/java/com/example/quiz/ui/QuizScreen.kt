package com.example.quiz.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.quiz.ui.components.ErrorContent
import com.example.quiz.ui.components.LoadingContent
import com.example.quiz.ui.screens.QuestionScreen
import com.example.quiz.ui.screens.ResultsScreen

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isLoading -> LoadingContent()
            
            !uiState.errorMessage.isNullOrBlank() -> ErrorContent(
                errorMessage = uiState.errorMessage.orEmpty(),
                onRetry = viewModel::retryLoading
            )
            
            uiState.isQuizCompleted -> ResultsScreen(
                uiState = uiState,
                onRestartQuiz = viewModel::restartQuiz
            )
            
            uiState.questions.isNotEmpty() -> QuestionScreen(
                uiState = uiState,
                onAnswerSelected = viewModel::selectAnswer,
                onSkipQuestion = viewModel::skipQuestion
            )
            
            else -> Text(
                text = "No questions available",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
