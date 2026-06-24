package com.example.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

enum class Screen {
    Dashboard,
    Learn,
    Play,
    Leaderboard,
    Profile
}

class GameViewModel(
    application: Application,
    private val repository: GameRepository
) : AndroidViewModel(application) {

    // Language State: true = Persian (Farsi), false = English
    var isPersian by mutableStateOf(true)
        private set

    // Current Screen
    var currentScreen by mutableStateOf(Screen.Dashboard)

    // Room Database Observables
    val levelProgressList: StateFlow<List<LevelProgress>> = repository.allLevels
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val userStats: StateFlow<UserStats?> = repository.userStats
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    // Active Level Selection
    var selectedLevelId by mutableStateOf<String?>("add_sub_1")
    var selectedCategory by mutableStateOf<String?>("ADD_SUB")

    // Active Play States
    var activeQuestionIndex by mutableStateOf(0)
    var selectedAnswerOption by mutableStateOf<String?>(null)
    var answerChecked by mutableStateOf(false)
    var answerIsCorrect by mutableStateOf(false)
    var correctAnswersCount by mutableStateOf(0)
    var isLevelPlayFinished by mutableStateOf(false)
    var earnedCoinsInLevel by mutableStateOf(0)
    var earnedXpInLevel by mutableStateOf(0)

    // Daily Challenge States
    var isDailyChallengeMode by mutableStateOf(false)
    var dailyChallengeQuestions by mutableStateOf<List<MathQuestion>>(emptyList())
    var dailyChallengeCompletedToday by mutableStateOf(false)

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // Seed defaults if empty
            repository.forceInitialSeedIfEmpty()
            checkDailyChallengeStatus()
        }
    }

    fun toggleLanguage() {
        isPersian = !isPersian
    }

    private suspend fun checkDailyChallengeStatus() {
        val stats = repository.userStats.stateIn(viewModelScope).value ?: UserStats()
        val lastClaimTime = stats.lastDailyChallengeTime
        val calendarNow = Calendar.getInstance()
        val calendarLast = Calendar.getInstance().apply { timeInMillis = lastClaimTime }

        dailyChallengeCompletedToday = lastClaimTime > 0 && 
                calendarNow.get(Calendar.YEAR) == calendarLast.get(Calendar.YEAR) &&
                calendarNow.get(Calendar.DAY_OF_YEAR) == calendarLast.get(Calendar.DAY_OF_YEAR)
    }

    fun selectLevelToLearn(levelId: String, category: String) {
        selectedLevelId = levelId
        selectedCategory = category
        currentScreen = Screen.Learn
    }

    fun selectLevelToPlay(levelId: String, category: String) {
        selectedLevelId = levelId
        selectedCategory = category
        resetPlayState()
        isDailyChallengeMode = false
        currentScreen = Screen.Play
    }

    fun startDailyChallenge() {
        // Build 5 randomized questions from all categories
        val allQuestionsList = MathData.questions.values.flatten()
        dailyChallengeQuestions = allQuestionsList.shuffled().take(5)
        resetPlayState()
        isDailyChallengeMode = true
        currentScreen = Screen.Play
    }

    private fun resetPlayState() {
        activeQuestionIndex = 0
        selectedAnswerOption = null
        answerChecked = false
        answerIsCorrect = false
        correctAnswersCount = 0
        isLevelPlayFinished = false
        earnedCoinsInLevel = 0
        earnedXpInLevel = 0
    }

    fun getSelectedLevelLesson(): LessonData? {
        return MathData.lessons[selectedLevelId]
    }

    fun getSelectedLevelQuestions(): List<MathQuestion> {
        if (isDailyChallengeMode) return dailyChallengeQuestions
        return MathData.questions[selectedLevelId] ?: emptyList()
    }

    fun checkAnswer(option: String) {
        if (answerChecked) return
        selectedAnswerOption = option
        val questions = getSelectedLevelQuestions()
        if (activeQuestionIndex >= questions.size) return

        val question = questions[activeQuestionIndex]
        answerIsCorrect = (option == question.correctAnswer)
        if (answerIsCorrect) {
            correctAnswersCount++
        }
        answerChecked = true
    }

    fun nextQuestionOrFinish() {
        val questions = getSelectedLevelQuestions()
        if (activeQuestionIndex < questions.size - 1) {
            activeQuestionIndex++
            selectedAnswerOption = null
            answerChecked = false
            answerIsCorrect = false
        } else {
            // Gameplay complete! Calculate rewards
            val count = correctAnswersCount
            val stars = when (count) {
                5 -> 3
                4, 3 -> 2
                2, 1 -> 1
                else -> 0
            }

            // Normal coins/XP
            var coinsReward = count * 10
            var xpReward = count * 15

            // Perfect bonus
            if (count == 5) {
                coinsReward += 30
                xpReward += 25
            }

            // Daily challenge yields 2x double awards
            if (isDailyChallengeMode) {
                coinsReward *= 2
                xpReward *= 2
            }

            earnedCoinsInLevel = coinsReward
            earnedXpInLevel = xpReward
            isLevelPlayFinished = true

            // Persist progress to DB
            viewModelScope.launch(Dispatchers.IO) {
                if (isDailyChallengeMode) {
                    val currentStats = repository.userStats.stateIn(viewModelScope).value ?: UserStats()
                    repository.updateUserStats(
                        currentStats.copy(
                            coins = currentStats.coins + coinsReward,
                            xp = currentStats.xp + xpReward,
                            lastDailyChallengeTime = System.currentTimeMillis()
                        )
                    )
                    dailyChallengeCompletedToday = true
                } else {
                    selectedLevelId?.let { levelId ->
                        repository.completeLevelAndUnlockNext(
                            levelId = levelId,
                            score = count,
                            stars = stars,
                            coinsEarned = coinsReward,
                            xpEarned = xpReward
                        )
                    }
                }
            }
        }
    }

    fun resetWholeGameProgress() {
        viewModelScope.launch(Dispatchers.IO) {
            // Seed a completely clean set of levels
            val cleanLevels = listOf(
                LevelProgress("add_sub_1", "ADD_SUB", 1, "Forest Addition (1-10)", "جمع جنگل (۱ تا ۱۰)", true, 0, 0, false),
                LevelProgress("add_sub_2", "ADD_SUB", 2, "Mountain Double Digits", "دو رقمی‌های کوهستان", false, 0, 0, false),
                LevelProgress("add_sub_3", "ADD_SUB", 3, "Chasing the Missing Math", "شکار مجهول‌های تفریق", false, 0, 0, false),

                LevelProgress("mul_div_1", "MUL_DIV", 1, "Multiplication Meadow", "دشت ضرب مقدماتی", true, 0, 0, false),
                LevelProgress("mul_div_2", "MUL_DIV", 2, "Division Depot", "انبار تقسیم و کسر", false, 0, 0, false),
                LevelProgress("mul_div_3", "MUL_DIV", 3, "Mixed Castle", "قلعه مخلوط ضرب و تقسیم", false, 0, 0, false),

                LevelProgress("geometry_1", "GEOMETRY", 1, "Shape Spotter (Vertices & Edges)", "شکل‌یاب (گوشه‌ها و لبه‌ها)", true, 0, 0, false),
                LevelProgress("geometry_2", "GEOMETRY", 2, "Perimeter Patrol", "گشت مرزی (محیط اشکال)", false, 0, 0, false),
                LevelProgress("geometry_3", "GEOMETRY", 3, "Area Archaeologist", "باستان‌شناس مساحت", false, 0, 0, false),

                LevelProgress("algebra_1", "ALGEBRA", 1, "Missing Balance (X + A = B)", "ترازوی مجهول (X + A = B)", true, 0, 0, false),
                LevelProgress("algebra_2", "ALGEBRA", 2, "Equation Enigma (AX + B = C)", "معمای معادله (AX + B = C)", false, 0, 0, false),
                LevelProgress("algebra_3", "ALGEBRA", 3, "Pattern Cryptography", "رمزنگاری الگوهای جبری", false, 0, 0, false)
            )
            repository.updateUserStats(UserStats())
            // Insert or replace all
            val dao = AppDatabase.getInstance(getApplication(), viewModelScope).gameProgressDao()
            dao.insertLevels(cleanLevels)
            checkDailyChallengeStatus()
        }
        resetPlayState()
        currentScreen = Screen.Dashboard
    }
}
