package com.example.quiz.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiz.ui.QuizUiState
import com.example.quiz.ui.components.AnswerOption
import com.example.quiz.ui.components.QuizHeader

@Composable
fun QuestionScreen(
    uiState: QuizUiState,
    onAnswerSelected: (Int) -> Unit,
    onSkipQuestion: () -> Unit
) {
    val currentQuestion = uiState.currentQuestion ?: return
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Progress and Streak Header (with embedded streak message)
        QuizHeader(
            currentQuestionNumber = uiState.currentQuestionIndex + 1,
            totalQuestions = uiState.totalQuestions,
            currentStreak = uiState.currentStreak,
            streakEmoji = uiState.streakEmoji,
            progress = uiState.progressPercentage,
            streakMessage = uiState.streakMessage
        )

        Spacer(modifier = Modifier.height(16.dp))

        QuestionCard(
            questionText = currentQuestion.question
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Answer Options
        currentQuestion.options.forEachIndexed { index, option ->
            AnswerOption(
                text = option,
                optionIndex = index,
                isSelected = uiState.selectedOptionIndex == index,
                isCorrect = index == currentQuestion.correctOptionIndex,
                showAnswer = uiState.showAnswer,
                onClick = { if (!uiState.showAnswer) onAnswerSelected(index) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Skip Button
        if (!uiState.showAnswer) {
            OutlinedButton(
                onClick = onSkipQuestion,
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Skip Question")
            }
        }
    }
}

@Composable
fun QuestionCard(
    questionText: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = questionText,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }

            // Subtle accent border
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                                Color.Transparent
                            )
                        )
                    )
                    .align(Alignment.BottomCenter)
            )
        }
    }
}