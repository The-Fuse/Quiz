package com.example.quiz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StreakIndicator(streak: Int, streakEmoji: String, streakMessage: String = "") {

    val circleSize = 40.dp

    val (primaryColor, textColor, borderColor) = when {
        streak >= 7 -> listOf(
            Color(0xFF4CAF50), Color(0xFFFFFFFF), Color(0xFF81C784)
        )

        streak >= 5 -> listOf(
            Color(0xFF2196F3), Color(0xFFFFFFFF), Color(0xFF64B5F6)
        )

        streak >= 3 -> listOf(
            Color(0xFF9C27B0), Color(0xFFFFFFFF), Color(0xFFBA68C8)
        )

        streak >= 1 -> listOf(
            Color(0xFFFF9800), Color(0xFFFFFFFF), Color(0xFFFFB74D)
        )

        else -> listOf(
            Color(0xFF424242), Color(0xFFE0E0E0), Color(0xFF757575)
        )
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (streakMessage.isNotEmpty()) {
            Text(
                text = streakMessage,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Start,
                fontSize = 12.sp
            )
        }

        // Circular streak indicator
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(circleSize)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(30.dp))
                    .background(primaryColor)
                    .border(
                        width = 2.dp,
                        color = borderColor,
                        shape = RoundedCornerShape(30.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = streakEmoji,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = streak.toString(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = textColor,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
