package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [LevelProgress::class, UserStats::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun gameProgressDao(): GameProgressDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context, coroutineScope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mathquest_database"
                )
                .addCallback(DatabaseCallback(coroutineScope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.gameProgressDao())
                }
            }
        }

        private suspend fun populateDatabase(dao: GameProgressDao) {
            // Seed UserStats
            dao.insertUserStats(UserStats())

            // Seed levels
            val defaultLevels = listOf(
                // 1. Addition & Subtraction
                LevelProgress(
                    levelId = "add_sub_1",
                    category = "ADD_SUB",
                    levelNumber = 1,
                    titleEn = "Forest Addition (1-10)",
                    titleFa = "جمع جنگل (۱ تا ۱۰)",
                    isUnlocked = true,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "add_sub_2",
                    category = "ADD_SUB",
                    levelNumber = 2,
                    titleEn = "Mountain Double Digits",
                    titleFa = "دو رقمی‌های کوهستان",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "add_sub_3",
                    category = "ADD_SUB",
                    levelNumber = 3,
                    titleEn = "Chasing the Missing Math",
                    titleFa = "شکار مجهول‌های تفریق",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),

                // 2. Multiplication & Division
                LevelProgress(
                    levelId = "mul_div_1",
                    category = "MUL_DIV",
                    levelNumber = 1,
                    titleEn = "Multiplication Meadow",
                    titleFa = "دشت ضرب مقدماتی",
                    isUnlocked = true,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "mul_div_2",
                    category = "MUL_DIV",
                    levelNumber = 2,
                    titleEn = "Division Depot",
                    titleFa = "انبار تقسیم و کسر",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "mul_div_3",
                    category = "MUL_DIV",
                    levelNumber = 3,
                    titleEn = "Mixed Operators Castle",
                    titleFa = "قلعه مخلوط ضرب و تقسیم",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),

                // 3. Geometry & Shapes
                LevelProgress(
                    levelId = "geometry_1",
                    category = "GEOMETRY",
                    levelNumber = 1,
                    titleEn = "Shape Spotter (Vertices & Edges)",
                    titleFa = "شکل‌یاب (گوشه‌ها و لبه‌ها)",
                    isUnlocked = true,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "geometry_2",
                    category = "GEOMETRY",
                    levelNumber = 2,
                    titleEn = "Perimeter Patrol",
                    titleFa = "گشت مرزی (محیط اشکال)",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "geometry_3",
                    category = "GEOMETRY",
                    levelNumber = 3,
                    titleEn = "Area Archaeologist",
                    titleFa = "باستان‌شناس مساحت",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),

                // 4. Algebra & Equations
                LevelProgress(
                    levelId = "algebra_1",
                    category = "ALGEBRA",
                    levelNumber = 1,
                    titleEn = "Missing Balance (X + A = B)",
                    titleFa = "ترازوی مجهول (X + A = B)",
                    isUnlocked = true,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "algebra_2",
                    category = "ALGEBRA",
                    levelNumber = 2,
                    titleEn = "Equation Enigma (AX + B = C)",
                    titleFa = "معمای معادله (AX + B = C)",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                ),
                LevelProgress(
                    levelId = "algebra_3",
                    category = "ALGEBRA",
                    levelNumber = 3,
                    titleEn = "Pattern Cryptography",
                    titleFa = "رمزنگاری الگوهای جبری",
                    isUnlocked = false,
                    stars = 0,
                    highScore = 0,
                    completed = false
                )
            )
            dao.insertLevels(defaultLevels)
        }
    }
}
