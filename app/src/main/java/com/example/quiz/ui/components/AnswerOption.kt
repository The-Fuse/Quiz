package com.example.quiz.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AnswerOption(
    text: String,
    optionIndex: Int,
    isSelected: Boolean,
    isCorrect: Boolean,
    showAnswer: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = when {
            showAnswer && isCorrect -> Color(0xFF4CAF50)
            showAnswer && isSelected && !isCorrect -> Color(0xFFF44336)
            isSelected && !showAnswer -> MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            else -> MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(300),
        label = "background color"
    )
    
    val borderColor by animateColorAsState(
        targetValue = when {
            showAnswer && isCorrect -> Color(0xFF4CAF50)
            showAnswer && isSelected && !isCorrect -> Color(0xFFF44336)
            isSelected && !showAnswer -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.outline
        },
        animationSpec = tween(300),
        label = "border color"
    )
    
    val textColor by animateColorAsState(
        targetValue = when {
            showAnswer && (isCorrect || (isSelected && !isCorrect)) -> Color.White
            else -> MaterialTheme.colorScheme.onSurface
        },
        animationSpec = tween(300),
        label = "text color"
    )
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = "${('A' + optionIndex)}. $text",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = textColor,
            modifier = Modifier.padding(16.dp)
        )
    }
}