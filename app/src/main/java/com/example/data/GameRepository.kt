package com.example.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val dao: GameProgressDao) {

    val allLevels: Flow<List<LevelProgress>> = dao.getAllLevelsFlow()
    val userStats: Flow<UserStats?> = dao.getUserStatsFlow()

    suspend fun updateLevel(level: LevelProgress) {
        dao.updateLevel(level)
    }

    suspend fun updateUserStats(stats: UserStats) {
        dao.insertUserStats(stats)
    }

    suspend fun forceInitialSeedIfEmpty() {
        val levels = dao.getAllLevels()
        if (levels.isEmpty()) {
            // Safe fallback if Callback didn't run immediately or delayed
            val defaultLevels = listOf(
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
            dao.insertLevels(defaultLevels)
            dao.insertUserStats(UserStats())
        }
    }

    suspend fun completeLevelAndUnlockNext(levelId: String, score: Int, stars: Int, coinsEarned: Int, xpEarned: Int) {
        val levels = dao.getAllLevels()
        val currentLevel = levels.find { it.levelId == levelId } ?: return

        // Update current level
        val updatedLevel = currentLevel.copy(
            completed = true,
            stars = maxOf(currentLevel.stars, stars),
            highScore = maxOf(currentLevel.highScore, score)
        )
        dao.updateLevel(updatedLevel)

        // Find next level in the same category
        val sameCategoryLevels = levels.filter { it.category == currentLevel.category }.sortedBy { it.levelNumber }
        val currentIndex = sameCategoryLevels.indexOfFirst { it.levelId == levelId }
        if (currentIndex != -1 && currentIndex < sameCategoryLevels.size - 1) {
            val nextLevel = sameCategoryLevels[currentIndex + 1]
            if (!nextLevel.isUnlocked) {
                dao.updateLevel(nextLevel.copy(isUnlocked = true))
            }
        }

        // Update User stats
        val currentStats = dao.getUserStats() ?: UserStats()
        val newXp = currentStats.xp + xpEarned
        val newCoins = currentStats.coins + coinsEarned

        // Calculate Rank based on total XP
        val rankEn = when {
            newXp >= 1500 -> "Math Overlord"
            newXp >= 1000 -> "Archmage of Numbers"
            newXp >= 600 -> "Equation Champion"
            newXp >= 300 -> "Geometry Knight"
            newXp >= 100 -> "Silver Explorer"
            else -> "Bronze Scholar"
        }
        val rankFa = when {
            newXp >= 1500 -> "فرمانروای ریاضیات"
            newXp >= 1000 -> "جادوگر ارشد اعداد"
            newXp >= 600 -> "قهرمان معادلات"
            newXp >= 300 -> "شوالیه هندسه"
            newXp >= 100 -> "کاوشگر نقره‌ای"
            else -> "دانش‌پژوه برنزی"
        }

        dao.insertUserStats(
            currentStats.copy(
                coins = newCoins,
                xp = newXp,
                currentLevelRankEn = rankEn,
                currentLevelRankFa = rankFa
            )
        )
    }

    suspend fun addCoinsAndXp(coins: Int, xp: Int) {
        val currentStats = dao.getUserStats() ?: UserStats()
        val newXp = currentStats.xp + xp
        val newCoins = currentStats.coins + coins
        dao.insertUserStats(currentStats.copy(coins = newCoins, xp = newXp))
    }
}
