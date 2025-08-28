# Quiz App 📱

A modern Android quiz application built with Jetpack Compose that fetches questions from a remote API and provides an interactive quiz experience with real-time feedback and performance tracking.

## Features ✨

- **Dynamic Quiz Questions**: Fetches quiz questions from a remote API
- **Interactive UI**: Built with Jetpack Compose for a smooth user experience
- **Real-time Feedback**: Immediate feedback on answers with visual indicators
- **Performance Tracking**: Track your quiz performance with detailed statistics
- **Streak Counter**: Monitor your consecutive correct answers
- **Custom Theming**: Modern Material 3 design with custom Poppins font family
- **Error Handling**: Robust error handling with user-friendly error messages
- **Loading States**: Smooth loading animations while fetching data

## Tech Stack 🛠️

### Core Technologies
- **Kotlin**: Primary programming language
- **Jetpack Compose**: Modern UI toolkit for building native Android UI
- **Material 3**: Latest Material Design components and theming
- **Android SDK**: Target SDK 36, Minimum SDK 24

### Architecture & Patterns
- **MVVM Architecture**: Model-View-ViewModel pattern for clean separation of concerns
- **Repository Pattern**: Centralized data access layer
- **Dependency Injection**: Hilt for dependency management
- **State Management**: Compose state management with ViewModels

### Networking & Data
- **Ktor Client**: HTTP client for API communication
- **Kotlinx Serialization**: JSON serialization/deserialization
- **Remote Data Source**: Fetches quiz data from GitHub Gist API

## Project Structure 📁

```
app/src/main/java/com/example/quiz/
├── MainActivity.kt                 # Entry point of the application
├── QuizApplication.kt             # Application class with Hilt setup
├── data/
│   ├── datasource/
│   │   └── QuizRemoteDataSource.kt # Remote data source implementation
│   ├── model/
│   │   ├── QuizData.kt            # Data models for quiz questions
│   │   └── Result.kt              # Result wrapper for API responses
│   └── repository/
│       └── QuizRepository.kt      # Repository implementation
├── di/
│   ├── NetworkModule.kt           # Network dependency injection
│   └── RepositoryModule.kt        # Repository dependency injection
├── network/
│   └── QuizApiService.kt          # API service interface and implementation
├── ui/
│   ├── QuizScreen.kt              # Main quiz screen composable
│   ├── QuizUiState.kt             # UI state management
│   ├── QuizViewModel.kt           # ViewModel for quiz logic
│   ├── components/
│   │   ├── AnswerOption.kt        # Individual answer option component
│   │   ├── ErrorContent.kt        # Error display component
│   │   ├── LoadingContent.kt      # Loading state component
│   │   ├── QuizHeader.kt          # Quiz header with progress
│   │   ├── StreakIndicator.kt     # Streak counter component
│   │   └── results/
│   │       ├── ActionButtons.kt   # Result screen action buttons
│   │       ├── CircularProgressCard.kt # Progress visualization
│   │       ├── PerformanceFeedback.kt  # Performance feedback
│   │       └── ResultStats.kt     # Statistical results display
│   ├── screens/
│   │   ├── QuestionScreen.kt      # Question display screen
│   │   └── ResultsScreen.kt       # Results summary screen
│   └── theme/
│       ├── Color.kt               # App color palette
│       ├── Theme.kt               # Material theme configuration
│       └── Type.kt                # Typography definitions
```

## Getting Started 🚀

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK API level 24 or higher
- Internet connection (for fetching quiz questions)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Quiz
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the Quiz directory and open it

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run the application**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

## API Integration 🌐

The app fetches quiz questions from a remote API:
- **Endpoint**: `https://gist.githubusercontent.com/dr-samrat/53846277a8fcb034e482906ccc0d12b2/raw`
- **Response Format**: JSON array of question objects
- **Question Structure**:
  ```json
  {
    "id": 1,
    "question": "What hidden feature do recent Android versions reveal when you tap the version number multiple times in Settings?",
    "options": [
      "Flappy Bird–style game",
      "Virtual pet",
      "Hidden performance menu",
      "System UI tuner"
    ],
    "correctOptionIndex": 0
  }
  ```

## Key Features Explained 📋

### Quiz Flow
1. **Loading**: App fetches questions from the remote API
2. **Question Display**: Shows one question at a time with multiple choice options
3. **Answer Selection**: User selects an answer with immediate visual feedback
4. **Progress Tracking**: Header shows current question number and progress
5. **Results**: Final screen displays performance statistics and streak information

### Performance Tracking
- **Score Percentage**: Overall quiz performance
- **Correct/Total Questions**: Detailed breakdown
- **Streak Counter**: Tracks consecutive correct answers
- **Visual Feedback**: Color-coded feedback for performance levels

### Error Handling
- **Network Errors**: Graceful handling of connectivity issues
- **API Errors**: User-friendly error messages for API failures
- **Retry Mechanism**: Option to retry failed operations

## License 📄

This project is licensed under the MIT License - see the LICENSE file for details.

**Note**: This app requires an active internet connection to fetch quiz questions from the remote API.