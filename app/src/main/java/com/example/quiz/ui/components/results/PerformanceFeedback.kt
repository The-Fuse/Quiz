package com.example.quiz.ui.components.results

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PerformanceFeedback(performanceData: PerformanceData) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = performanceData.emoji,
            style = MaterialTheme.typography.displayLarge,
            fontSize = 80.sp
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = performanceData.title,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = performanceData.color
        )
        
        Text(
            text = performanceData.message,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

data class PerformanceData(
    val emoji: String,
    val title: String,
    val message: String,
    val color: Color
)

fun getPerformanceData(percentage: Int): PerformanceData {
    return when {
        percentage >= 90 -> PerformanceData(
            emoji = "🎉",
            title = "Outstanding!",
            message = "You're a quiz master! Excellent performance.",
            color = Color(0xFF4CAF50)
        )
        percentage >= 80 -> PerformanceData(
            emoji = "🌟",
            title = "Great Job!",
            message = "Well done! You really know your stuff.",
            color = Color(0xFF2196F3)
        )
        percentage >= 70 -> PerformanceData(
            emoji = "👏",
            title = "Good Work!",
            message = "Nice job! Keep up the good effort.",
            color = Color(0xFFFF9800)
        )
        percentage >= 60 -> PerformanceData(
            emoji = "👍",
            title = "Not Bad!",
            message = "Good attempt! There's room for improvement.",
            color = Color(0xFFFFEB3B)
        )
        else -> PerformanceData(
            emoji = "💪",
            title = "Keep Trying!",
            message = "Don't give up! Practice makes perfect.",
            color = Color(0xFFFF5722)
        )
    }
}