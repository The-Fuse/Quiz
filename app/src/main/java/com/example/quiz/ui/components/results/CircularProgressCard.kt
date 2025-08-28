package com.example.quiz.ui.components.results

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CircularProgressCard(
    score: Int,
    totalQuestions: Int,
    animatedPercentage: Float,
    performanceColor: Color
) {
    Card(
        modifier = Modifier
            .size(280.dp)
            .shadow(
                elevation = 16.dp,
                shape = CircleShape,
                ambientColor = performanceColor.copy(alpha = 0.3f),
                spotColor = performanceColor.copy(alpha = 0.3f)
            ),
        shape = CircleShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier.size(220.dp)
            ) {
                val outlineColor = Color(0xFF9E9E9E)
                drawCircularProgress(
                    percentage = animatedPercentage / 100f,
                    color = performanceColor,
                    backgroundColor = outlineColor.copy(alpha = 0.2f),
                    strokeWidth = 20.dp.toPx()
                )
            }
            
            // Score Display
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${animatedPercentage.toInt()}%",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = performanceColor,
                    fontSize = 48.sp
                )
                
                Text(
                    text = "${score}/${totalQuestions}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Text(
                    text = "Correct Answers",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun DrawScope.drawCircularProgress(
    percentage: Float,
    color: Color,
    backgroundColor: Color,
    strokeWidth: Float
) {
    val sweepAngle = 360 * percentage
    val startAngle = -90f
    
    // Background circle
    drawArc(
        color = backgroundColor,
        startAngle = 0f,
        sweepAngle = 360f,
        useCenter = false,
        style = Stroke(width = strokeWidth),
        size = Size(size.width, size.height)
    )
    
    // Progress arc
    drawArc(
        color = color,
        startAngle = startAngle,
        sweepAngle = sweepAngle,
        useCenter = false,
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
        size = Size(size.width, size.height)
    )
}