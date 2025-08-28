package com.example.quiz.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quiz.data.model.Result
import com.example.quiz.data.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: QuizRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()
    
    init {
        loadQuestions()
    }
    
    fun loadQuestions() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            
            when (val result = repository.getQuestions()) {
                is Result.Success -> {
                    _uiState.value = _uiState.value.copy(
                        questions = result.data,
                        isLoading = false,
                        errorMessage = null
                    )
                }
                is Result.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.exception.message ?: "Unknown error occurred"
                    )
                }
                is Result.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }
    
    fun selectAnswer(optionIndex: Int) {
        val currentState = _uiState.value
        val currentQuestion = currentState.currentQuestion ?: return
        
        if (currentState.selectedOptionIndex != null) return
        
        val isCorrect = optionIndex == currentQuestion.correctOptionIndex
        val newAnswer = UserQuizAnswer(
            questionId = currentQuestion.id,
            selectedOptionIndex = optionIndex,
            isCorrect = isCorrect,
            isSkipped = false
        )
        
        val newAnswers = currentState.userAnswers + newAnswer
        val newStreak = if (isCorrect) currentState.currentStreak + 1 else 0
        val newLongestStreak = maxOf(currentState.longestStreak, newStreak)
        
        // Check for achievements
        val updatedAchievements = checkAndUpdateAchievements(currentState, newAnswers, newStreak)
        
        _uiState.value = currentState.copy(
            selectedOptionIndex = optionIndex,
            showAnswer = true,
            userAnswers = newAnswers,
            currentStreak = newStreak,
            longestStreak = newLongestStreak,
            achievements = updatedAchievements
        )

        
        // Auto-advance after 2 seconds
        viewModelScope.launch {
            delay(2000)
            advanceToNextQuestion()
        }
    }
    
    fun skipQuestion() {
        val currentState = _uiState.value
        val currentQuestion = currentState.currentQuestion ?: return
        
        val newAnswer = UserQuizAnswer(
            questionId = currentQuestion.id,
            selectedOptionIndex = null,
            isCorrect = false,
            isSkipped = true
        )
        
        val newAnswers = currentState.userAnswers + newAnswer
        val newStreak = 0 // Reset streak on skip
        
        _uiState.value = currentState.copy(
            userAnswers = newAnswers,
            currentStreak = newStreak
        )
        
        advanceToNextQuestion()
    }
    
    private fun advanceToNextQuestion() {
        val currentState = _uiState.value
        val nextIndex = currentState.currentQuestionIndex + 1
        
        if (nextIndex >= currentState.questions.size) {
            // Quiz completed
            _uiState.value = currentState.copy(
                isQuizCompleted = true,
                selectedOptionIndex = null,
                showAnswer = false
            )
        } else {
            // Move to next question
            _uiState.value = currentState.copy(
                currentQuestionIndex = nextIndex,
                selectedOptionIndex = null,
                showAnswer = false
            )
        }
    }
    
    fun restartQuiz() {
        _uiState.value = _uiState.value.copy(
            currentQuestionIndex = 0,
            selectedOptionIndex = null,
            showAnswer = false,
            userAnswers = emptyList(),
            currentStreak = 0,
            longestStreak = 0,
            isQuizCompleted = false
        )
    }
    
    fun retryLoading() {
        loadQuestions()
    }
    
    private fun checkAndUpdateAchievements(
        currentState: QuizUiState,
        newAnswers: List<UserQuizAnswer>,
        newStreak: Int
    ): List<Achievement> {
        val currentAchievements = currentState.achievements.ifEmpty { 
            Achievement.allAchievements.map { it.copy() }
        }
        
        return currentAchievements.map { achievement ->
            if (achievement.isUnlocked) return@map achievement
            
            val shouldUnlock = when (achievement.id) {
                "streak_3" -> newStreak >= 3
                "streak_5" -> newStreak >= 5  
                "streak_7" -> newStreak >= 7
                "perfect" -> {
                    // Check if quiz is complete and all answers are correct
                    val isQuizComplete = newAnswers.size == currentState.questions.size
                    val allCorrect = newAnswers.all { it.isCorrect }
                    isQuizComplete && allCorrect
                }
                "speed_demon" -> {
                    // Check if quiz is complete and no questions were skipped
                    val isQuizComplete = newAnswers.size == currentState.questions.size
                    val noSkips = newAnswers.none { it.isSkipped }
                    isQuizComplete && noSkips
                }
                "comeback_kid" -> {
                    // Check if user got 3 streak after having a wrong answer
                    val hasWrongAnswer = newAnswers.any { !it.isCorrect && !it.isSkipped }
                    hasWrongAnswer && newStreak >= 3
                }
                else -> false
            }
            
            achievement.copy(isUnlocked = shouldUnlock)
        }
    }
}