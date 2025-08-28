package com.example.quiz.ui

import com.example.quiz.data.model.Question

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val showAnswer: Boolean = false,
    val userAnswers: List<UserQuizAnswer> = emptyList(),
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val isQuizCompleted: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val achievements: List<Achievement> = emptyList()
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)
    
    val score: Int
        get() = userAnswers.count { it.isCorrect }
    
    val totalQuestions: Int
        get() = questions.size
    
    val skippedCount: Int
        get() = userAnswers.count { it.isSkipped }
    
    val progressPercentage: Float
        get() = if (totalQuestions > 0) (currentQuestionIndex.toFloat() / totalQuestions) else 0f
    
    val streakMessage: String
        get() = when (currentStreak) {
            0 -> ""
            1 -> "Good start!"
            2 -> "Getting hot!"
            3 -> "ON FIRE!"
            4 -> "UNSTOPPABLE!"
            5 -> "LEGENDARY!"
            in 6..7 -> "GODLIKE!"
            in 8..9 -> "PERFECTIONIST!"
            else -> "QUIZ MASTER!"
        }
    
    val streakEmoji: String
        get() = when (currentStreak) {
            0 -> "🔥"
            in 1..2 -> "🔥"
            in 3..4 -> "🚀"
            in 5..6 -> "⭐"
            in 7..8 -> "👑"
            else -> "🏆"
        }
}

data class UserQuizAnswer(
    val questionId: Int,
    val selectedOptionIndex: Int? = null,
    val isCorrect: Boolean = false,
    val isSkipped: Boolean = false
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val isUnlocked: Boolean = false
) {
    companion object {
        val allAchievements = listOf(
            Achievement("streak_3", "Hot Streak", "Get 3 answers correct in a row", "🔥"),
            Achievement("streak_5", "On Fire", "Get 5 answers correct in a row", "🚀"),
            Achievement("streak_7", "Unstoppable", "Get 7 answers correct in a row", "👑"),
            Achievement("perfect", "Perfect Score", "Answer all questions correctly", "🏆"),
            Achievement("speed_demon", "Speed Demon", "Complete quiz without skipping", "⚡"),
            Achievement("comeback_kid", "Comeback Kid", "Get 3 streak after wrong answer", "💪")
        )
    }
}