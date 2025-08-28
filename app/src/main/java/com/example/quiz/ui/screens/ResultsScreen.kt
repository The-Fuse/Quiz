package com.example.quiz.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.dp
import com.example.quiz.ui.QuizUiState
import com.example.quiz.ui.components.results.*

@Composable
fun ResultsScreen(
    uiState: QuizUiState,
    onRestartQuiz: () -> Unit
) {
    val percentage = (uiState.score.toFloat() / uiState.totalQuestions * 100).toInt()
    val scrollState = rememberScrollState()
    
    // Animations
    var isVisible by remember { mutableStateOf(false) }
    val animatedPercentage by animateFloatAsState(
        targetValue = if (isVisible) percentage.toFloat() else 0f,
        animationSpec = tween(durationMillis = 2000, easing = EaseOutBounce),
        label = "percentage"
    )
    
    LaunchedEffect(Unit) {
        isVisible = true
    }
    
    // Performance evaluation
    val performanceData = getPerformanceData(percentage)
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.background.copy(alpha = 0.8f)
                    )
                )
            )
            .verticalScroll(scrollState)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        
        // Animated Header
        AnimatedVisibility(
            visible = isVisible,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = tween(800)
            ) + fadeIn()
        ) {
            PerformanceFeedback(performanceData = performanceData)
        }
        
        Spacer(modifier = Modifier.height(40.dp))
        
        // Circular Progress Score
        AnimatedVisibility(
            visible = isVisible,
            enter = scaleIn(
                animationSpec = tween(1000, delayMillis = 300)
            ) + fadeIn(animationSpec = tween(1000, delayMillis = 300))
        ) {
            CircularProgressCard(
                score = uiState.score,
                totalQuestions = uiState.totalQuestions,
                animatedPercentage = animatedPercentage,
                performanceColor = performanceData.color
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))

        AnimatedVisibility(
            visible = isVisible,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = tween(800, delayMillis = 600)
            ) + fadeIn(animationSpec = tween(800, delayMillis = 600))
        ) {
            StatsGrid(uiState = uiState)
        }
        
        // Achievements Section
        val unlockedAchievements = uiState.achievements.filter { it.isUnlocked }
        if (unlockedAchievements.isNotEmpty()) {
            Spacer(modifier = Modifier.height(32.dp))
            
            AnimatedVisibility(
                visible = isVisible,
                enter = slideInVertically(
                    initialOffsetY = { it },
                    animationSpec = tween(800, delayMillis = 800)
                ) + fadeIn(animationSpec = tween(800, delayMillis = 800))
            ) {
                AchievementsSection(achievements = unlockedAchievements)
            }
        }
        
        Spacer(modifier = Modifier.height(40.dp))

        AnimatedVisibility(
            visible = isVisible,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = tween(800, delayMillis = 1000)
            ) + fadeIn(animationSpec = tween(800, delayMillis = 1000))
        ) {
            TryAgainButton(onRestartQuiz = onRestartQuiz)
        }
        
        Spacer(modifier = Modifier.height(20.dp))
    }
}
