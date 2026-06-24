package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "level_progress")
data class LevelProgress(
    @PrimaryKey val levelId: String,
    val category: String, // "ADD_SUB", "MUL_DIV", "GEOMETRY", "ALGEBRA"
    val levelNumber: Int,
    val titleEn: String,
    val titleFa: String,
    val isUnlocked: Boolean,
    val stars: Int, // 0 to 3
    val highScore: Int,
    val completed: Boolean
)

@Entity(tableName = "user_stats")
data class UserStats(
    @PrimaryKey val id: Int = 1,
    val coins: Int = 100,
    val xp: Int = 0,
    val currentLevelRankEn: String = "Bronze Scholar",
    val currentLevelRankFa: String = "دانش‌پژوه برنزی",
    val lastDailyChallengeTime: Long = 0L
)

@Dao
interface GameProgressDao {
    @Query("SELECT * FROM level_progress ORDER BY category, levelNumber ASC")
    fun getAllLevelsFlow(): Flow<List<LevelProgress>>

    @Query("SELECT * FROM level_progress ORDER BY category, levelNumber ASC")
    suspend fun getAllLevels(): List<LevelProgress>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLevels(levels: List<LevelProgress>)

    @Update
    suspend fun updateLevel(level: LevelProgress)

    @Query("SELECT * FROM user_stats WHERE id = 1")
    fun getUserStatsFlow(): Flow<UserStats?>

    @Query("SELECT * FROM user_stats WHERE id = 1")
    suspend fun getUserStats(): UserStats?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserStats(stats: UserStats)
}

// Localization Helpers
object LocalizationUtils {
    private val EN_DIGITS = charArrayOf('0', '1', '2', '3', '4', '5', '6', '7', '8', '9')
    private val FA_DIGITS = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')

    fun formatNumber(number: Int, isPersian: Boolean): String {
        return formatString(number.toString(), isPersian)
    }

    fun formatString(text: String, isPersian: Boolean): String {
        if (!isPersian) return text
        val builder = StringBuilder()
        for (char in text) {
            val index = EN_DIGITS.indexOf(char)
            if (index != -1) {
                builder.append(FA_DIGITS[index])
            } else {
                builder.append(char)
            }
        }
        return builder.toString()
    }
}
