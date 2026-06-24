package com.example

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.*
import com.example.ui.GameViewModel
import com.example.ui.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current.applicationContext as Application
            val database = AppDatabase.getInstance(context, rememberCoroutineScope())
            val repository = GameRepository(database.gameProgressDao())

            val viewModel: GameViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return GameViewModel(context, repository) as T
                    }
                }
            )

            MathQuestApp(viewModel)
        }
    }
}

// Interactive Bilingual Dictionary
object Trans {
    private val dict = mapOf(
        "app_name" to Pair("MathQuest", "ریاضی‌کویست"),
        "creator" to Pair("Fayaz Sakhavat", "فیاض سخاوت"),
        "created_by" to Pair("Created by Fayaz Sakhavat", "ساخته شده توسط فیاض سخاوت"),
        "bilingual_title" to Pair("Bilingual Educational Math Game", "بازی دوزبانه آموزش ریاضی"),
        "subtitle" to Pair("Gamified Education | Completely Free & Offline", "ترکیب بازی و آموزش | کاملاً رایگان و آفلاین"),
        "choose_category" to Pair("Choose a Category", "دسته‌بندی موضوعی را انتخاب کنید"),
        "add_sub" to Pair("Addition & Subtraction", "جمع و تفریق"),
        "mul_div" to Pair("Multiplication & Division", "ضرب و تقسیم"),
        "geometry" to Pair("Geometry & Shapes", "هندسه و اشکال"),
        "algebra" to Pair("Algebra & Equations", "جبر و معادلات"),
        "learn" to Pair("Learn", "آموزش"),
        "play" to Pair("Play", "بازی/کویست"),
        "daily_challenge" to Pair("Daily Challenge", "چالش روزانه"),
        "daily_desc" to Pair("Get 2x rewards with randomized mixed math challenges!", "چالش مخلوط ریاضی با ۲ برابر جایزه و امتیاز!"),
        "locked" to Pair("Locked", "قفل شده"),
        "score" to Pair("Score", "امتیاز"),
        "highscore" to Pair("Highscore", "بهترین رکورد"),
        "lvl" to Pair("Lvl", "سطح"),
        "coins" to Pair("Coins", "سکه"),
        "xp" to Pair("XP", "تجربه"),
        "rank" to Pair("Math Rank", "رتبه ریاضی‌دان"),
        "dashboard" to Pair("Quests", "ماموریت‌ها"),
        "leaderboard" to Pair("Champions", "قهرمانان"),
        "profile" to Pair("Profile", "پروفایل"),
        "reset" to Pair("Reset Game Progress", "پاک کردن و شروع مجدد بازی"),
        "reset_warn" to Pair("Are you sure? This will delete all your coins, levels, and stars!", "آیا مطمئن هستید؟ تمامی ستاره‌ها، سکه‌ها و سطوح شما پاک خواهند شد!"),
        "cancel" to Pair("Cancel", "انصراف"),
        "lesson_title" to Pair("Lesson Room", "اتاق آموزش"),
        "start_quest" to Pair("Start Play Quest", "شروع کویست ریاضی"),
        "go_back" to Pair("Go Back", "برگشت"),
        "question" to Pair("Question", "سوال"),
        "submit" to Pair("Check Answer", "بررسی پاسخ"),
        "correct" to Pair("Brilliant! Correct Answer", "آفرین! پاسخ درست است"),
        "incorrect" to Pair("Let's Learn! Incorrect Answer", "بیا یاد بگیریم! پاسخ اشتباه است"),
        "explanation" to Pair("Explanation", "توضیحات حل مسئله"),
        "next" to Pair("Next Question", "سوال بعدی"),
        "finish" to Pair("Finish Quest", "پایان ماموریت"),
        "passed" to Pair("Quest Passed!", "ماموریت با موفقیت انجام شد!"),
        "failed" to Pair("Keep Practicing!", "نیاز به تمرین بیشتر!"),
        "correct_count" to Pair("Correct Answers", "پاسخ‌های صحیح"),
        "earned_coins" to Pair("Coins Gained", "سکه‌های کسب شده"),
        "earned_xp" to Pair("XP Earned", "امتیازهای دریافتی"),
        "continue_btn" to Pair("Collect Rewards", "دریافت جایزه و ادامه"),
        "completed" to Pair("Completed", "انجام شده"),
        "tutorial_prompt" to Pair("Look at the dynamic explanation diagram above:", "به نمودار آموزشی پویا در بالا نگاه کنید:"),
        "your_rank" to Pair("Your Current Level Rank:", "رتبه علمی فعلی شما:"),
        "total_stats" to Pair("Total Achievements:", "مجموع دستاوردها:"),
        "perfect_score" to Pair("Perfect Quest! Extra Bonus Awarded!", "ماموریت بی‌نقص! سکه و امتیاز هدیه دریافت شد!")
    )

    fun get(key: String, isPersian: Boolean): String {
        val pair = dict[key] ?: return key
        return if (isPersian) pair.second else pair.first
    }
}

@Composable
fun MathQuestApp(viewModel: GameViewModel) {
    val isPersian = viewModel.isPersian
    val currentScreen = viewModel.currentScreen
    val levels by viewModel.levelProgressList.collectAsStateWithLifecycle()
    val stats by viewModel.userStats.collectAsStateWithLifecycle()

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF0F172A), Color(0xFF1E293B)) // Deep dark premium background
    )

    // Splash screen simulation
    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(1800)
        showSplash = false
    }

    if (showSplash) {
        SplashScreenLayout(isPersian)
    } else {
        Scaffold(
            bottomBar = {
                BottomNavigationBar(
                    currentScreen = currentScreen,
                    onNavigate = { viewModel.currentScreen = it },
                    isPersian = isPersian
                )
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(backgroundBrush)
                    .padding(innerPadding)
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Top App Bar
                    TopHeaderBar(
                        isPersian = isPersian,
                        userStats = stats,
                        onLanguageToggle = { viewModel.toggleLanguage() }
                    )

                    // Creator Display under TopBar
                    CreatorTicker(isPersian = isPersian)

                    // Screens Content with slide animations
                    Box(modifier = Modifier.weight(1f)) {
                        when (currentScreen) {
                            Screen.Dashboard -> DashboardScreen(
                                isPersian = isPersian,
                                levels = levels,
                                stats = stats,
                                onLearnClick = { id, cat -> viewModel.selectLevelToLearn(id, cat) },
                                onPlayClick = { id, cat -> viewModel.selectLevelToPlay(id, cat) },
                                onDailyChallenge = { viewModel.startDailyChallenge() },
                                dailyCompleted = viewModel.dailyChallengeCompletedToday
                            )
                            Screen.Learn -> LearnScreen(
                                isPersian = isPersian,
                                lesson = viewModel.getSelectedLevelLesson(),
                                levelId = viewModel.selectedLevelId ?: "",
                                onBack = { viewModel.currentScreen = Screen.Dashboard },
                                onStartPlay = {
                                    viewModel.selectedLevelId?.let { id ->
                                        viewModel.selectLevelToPlay(id, viewModel.selectedCategory ?: "ADD_SUB")
                                    }
                                }
                            )
                            Screen.Play -> PlayScreen(
                                isPersian = isPersian,
                                viewModel = viewModel
                            )
                            Screen.Leaderboard -> LeaderboardScreen(
                                isPersian = isPersian,
                                playerXp = stats?.xp ?: 0
                            )
                            Screen.Profile -> ProfileScreen(
                                isPersian = isPersian,
                                stats = stats,
                                levels = levels,
                                onReset = { viewModel.resetWholeGameProgress() }
                            )
                        }
                    }
                }
            }
        }
    }
}

// Splash Screen
@Composable
fun SplashScreenLayout(isPersian: Boolean) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0F172A), Color(0xFF030712)))),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Image(
                painter = androidx.compose.ui.res.painterResource(id = R.drawable.img_app_icon_1782262642870),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(140.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .border(2.dp, Color(0xFF38BDF8), RoundedCornerShape(32.dp))
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = Trans.get("app_name", isPersian),
                style = TextStyle(
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    letterSpacing = 1.sp
                )
            )

            Text(
                text = Trans.get("bilingual_title", isPersian),
                style = TextStyle(
                    fontSize = 18.sp,
                    color = Color(0xFF38BDF8),
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Pulse Creator Label
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF38BDF8).copy(alpha = 0.15f))
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = Trans.get("created_by", isPersian),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8)
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = Trans.get("subtitle", isPersian),
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}

// Creator Banner Ticker
@Composable
fun CreatorTicker(isPersian: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF38BDF8).copy(alpha = 0.08f))
            .padding(vertical = 4.dp, horizontal = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = Color(0xFFFBBF24),
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = Trans.get("created_by", isPersian),
            style = TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF38BDF8),
                letterSpacing = 0.5.sp
            )
        )
        Spacer(modifier = Modifier.width(6.dp))
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = Color(0xFFFBBF24),
            modifier = Modifier.size(12.dp)
        )
    }
}

// Top Header Bar containing User details and Language Switcher
@Composable
fun TopHeaderBar(
    isPersian: Boolean,
    userStats: UserStats?,
    onLanguageToggle: () -> Unit
) {
    val stats = userStats ?: UserStats()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Stats Section
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Coins Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFBBF24).copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.MonetizationOn,
                        contentDescription = "Coins",
                        tint = Color(0xFFFBBF24),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = LocalizationUtils.formatNumber(stats.coins, isPersian),
                        color = Color(0xFFFBBF24),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // XP Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF10B981).copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = "XP",
                        tint = Color(0xFF10B981),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = LocalizationUtils.formatString("${stats.xp} XP", isPersian),
                        color = Color(0xFF10B981),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            // Language Toggle Button (Playful Capsule Shape)
            Button(
                onClick = onLanguageToggle,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38BDF8)),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(34.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = "Language",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (isPersian) "English" else "فارسی",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

// Bottom Navigation Tabs
@Composable
fun BottomNavigationBar(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit,
    isPersian: Boolean
) {
    NavigationBar(
        containerColor = Color(0xFF0F172A),
        contentColor = Color.White,
        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        val items = listOf(
            Triple(Screen.Dashboard, Icons.Default.Map, "dashboard"),
            Triple(Screen.Leaderboard, Icons.Default.Leaderboard, "leaderboard"),
            Triple(Screen.Profile, Icons.Default.Person, "profile")
        )

        items.forEach { (screen, icon, labelKey) ->
            NavigationBarItem(
                selected = currentScreen == screen,
                onClick = { onNavigate(screen) },
                icon = { Icon(imageVector = icon, contentDescription = null) },
                label = {
                    Text(
                        text = Trans.get(labelKey, isPersian),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF38BDF8),
                    selectedTextColor = Color(0xFF38BDF8),
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color(0xFF38BDF8).copy(alpha = 0.15f)
                )
            )
        }
    }
}

// -----------------------------------------------------------------
// SCREEN 1: DASHBOARD / QUEST MAP
// -----------------------------------------------------------------
@Composable
fun DashboardScreen(
    isPersian: Boolean,
    levels: List<LevelProgress>,
    stats: UserStats?,
    onLearnClick: (String, String) -> Unit,
    onPlayClick: (String, String) -> Unit,
    onDailyChallenge: () -> Unit,
    dailyCompleted: Boolean
) {
    val categories = listOf(
        Pair("ADD_SUB", Trans.get("add_sub", isPersian)),
        Pair("MUL_DIV", Trans.get("mul_div", isPersian)),
        Pair("GEOMETRY", Trans.get("geometry", isPersian)),
        Pair("ALGEBRA", Trans.get("algebra", isPersian))
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
    ) {
        // Daily Challenge Hero Card
        item {
            DailyChallengeCard(
                isPersian = isPersian,
                onDailyChallenge = onDailyChallenge,
                completedToday = dailyCompleted
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Text(
                text = Trans.get("choose_category", isPersian),
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        // Loop over categories and draw level chains
        items(categories) { (categoryKey, categoryName) ->
            CategorySection(
                categoryKey = categoryKey,
                categoryName = categoryName,
                levels = levels.filter { it.category == categoryKey },
                isPersian = isPersian,
                onLearnClick = onLearnClick,
                onPlayClick = onPlayClick
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun DailyChallengeCard(
    isPersian: Boolean,
    onDailyChallenge: () -> Unit,
    completedToday: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                border = BorderStroke(2.dp, Brush.horizontalGradient(listOf(Color(0xFFFBBF24), Color(0xFFEC4899)))),
                shape = RoundedCornerShape(16.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1B4B).copy(alpha = 0.8f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFEC4899).copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            tint = Color(0xFFEC4899),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = Trans.get("daily_challenge", isPersian),
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    )
                }

                Badge(
                    containerColor = if (completedToday) Color(0xFF10B981) else Color(0xFFEC4899),
                    contentColor = Color.White,
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    Text(
                        text = if (completedToday) Trans.get("completed", isPersian) else "2x REWARDS",
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = Trans.get("daily_desc", isPersian),
                style = TextStyle(
                    fontSize = 13.sp,
                    color = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onDailyChallenge,
                enabled = !completedToday,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEC4899),
                    disabledContainerColor = Color.DarkGray
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (completedToday) "Challenge Complete" else Trans.get("play", isPersian),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun CategorySection(
    categoryKey: String,
    categoryName: String,
    levels: List<LevelProgress>,
    isPersian: Boolean,
    onLearnClick: (String, String) -> Unit,
    onPlayClick: (String, String) -> Unit
) {
    val catColor = when (categoryKey) {
        "ADD_SUB" -> Color(0xFF38BDF8)
        "MUL_DIV" -> Color(0xFF818CF8)
        "GEOMETRY" -> Color(0xFF34D399)
        else -> Color(0xFFF472B6)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF1E293B).copy(alpha = 0.5f))
            .border(1.dp, catColor.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(catColor)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = categoryName,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Grid of levels in this category
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            levels.forEach { level ->
                LevelRowItem(
                    level = level,
                    color = catColor,
                    isPersian = isPersian,
                    onLearnClick = { onLearnClick(level.levelId, categoryKey) },
                    onPlayClick = { onPlayClick(level.levelId, categoryKey) }
                )
            }
        }
    }
}

@Composable
fun LevelRowItem(
    level: LevelProgress,
    color: Color,
    isPersian: Boolean,
    onLearnClick: () -> Unit,
    onPlayClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .opacity(if (level.isUnlocked) 1.0f else 0.5f),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Level Title and Stats
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(color.copy(alpha = 0.2f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = Trans.get("lvl", isPersian) + " " + LocalizationUtils.formatNumber(level.levelNumber, isPersian),
                            style = TextStyle(
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = color
                            )
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    if (level.completed) {
                        Row {
                            repeat(3) { index ->
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = if (index < level.stars) Color(0xFFFBBF24) else Color.DarkGray,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (isPersian) level.titleFa else level.titleEn,
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )

                if (level.highScore > 0) {
                    Text(
                        text = Trans.get("highscore", isPersian) + ": " + LocalizationUtils.formatString("${level.highScore}/5", isPersian),
                        fontSize = 11.sp,
                        color = Color.LightGray
                    )
                }
            }

            // Unlocked state operations
            if (level.isUnlocked) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Learn Button
                    IconButton(
                        onClick = onLearnClick,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Learn",
                            tint = Color.LightGray,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Play Button
                    Button(
                        onClick = onPlayClick,
                        colors = ButtonDefaults.buttonColors(containerColor = color),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Play",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = Trans.get("play", isPersian),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = Color.Gray,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = Trans.get("locked", isPersian),
                        color = Color.Gray,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

fun Modifier.opacity(value: Float): Modifier = this.then(
    Modifier.graphicsLayer { alpha = value }
)

// -----------------------------------------------------------------
// SCREEN 2: LEARN SCREEN (VISUAL & TEXT TUTORIALS)
// -----------------------------------------------------------------
@Composable
fun LearnScreen(
    isPersian: Boolean,
    lesson: LessonData?,
    levelId: String,
    onBack: () -> Unit,
    onStartPlay: () -> Unit
) {
    if (lesson == null) return

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        // Back Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = Trans.get("lesson_title", isPersian),
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lesson Body Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Category Title
                Text(
                    text = if (isPersian) lesson.titleFa else lesson.titleEn,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF38BDF8)
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Lesson Illustration (Interactive Canvas!)
                Text(
                    text = Trans.get("tutorial_prompt", isPersian),
                    fontSize = 12.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF0F172A))
                        .border(1.dp, Color(0xFF38BDF8).copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    DynamicLessonVisualizer(
                        levelId = levelId,
                        isPersian = isPersian,
                        hintEn = lesson.visualHintEn,
                        hintFa = lesson.visualHintFa
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lesson Explanatory Text
                Text(
                    text = if (isPersian) lesson.textFa else lesson.textEn,
                    style = TextStyle(
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Example Box
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF38BDF8).copy(alpha = 0.12f))
                        .padding(12.dp)
                ) {
                    Column {
                        Text(
                            text = if (isPersian) "مثال:" else "Example:",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF38BDF8),
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isPersian) lesson.exampleFa else lesson.exampleEn,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                border = BorderStroke(1.dp, Color.Gray),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text(text = Trans.get("go_back", isPersian), color = Color.White)
            }

            Button(
                onClick = onStartPlay,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1.5f)
                    .height(50.dp)
            ) {
                Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = Trans.get("start_quest", isPersian), fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Draw creative dynamic graphics using Compose Canvas depending on the active lesson
@Composable
fun DynamicLessonVisualizer(
    levelId: String,
    isPersian: Boolean,
    hintEn: String,
    hintFa: String
) {
    if (levelId.startsWith("geometry_1")) {
        // Draw primary shapes
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Triangle
            val triPath = Path().apply {
                moveTo(size.width * 0.15f, size.height * 0.75f)
                lineTo(size.width * 0.35f, size.height * 0.25f)
                lineTo(size.width * 0.55f, size.height * 0.75f)
                close()
            }
            drawPath(triPath, Color(0xFF38BDF8), style = Stroke(width = 4.dp.toPx()))

            // Square
            drawRect(
                color = Color(0xFF34D399),
                topLeft = Offset(size.width * 0.65f, size.height * 0.35f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.2f, size.width * 0.2f),
                style = Stroke(width = 4.dp.toPx())
            )
        }
    } else if (levelId.startsWith("geometry_2")) {
        // Perimeter illustration
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                color = Color(0xFFFBBF24),
                topLeft = Offset(size.width * 0.3f, size.height * 0.25f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.4f, size.height * 0.5f),
                style = Stroke(width = 4.dp.toPx())
            )
        }
        Text(
            text = if (isPersian) "جمع دور تا دور شکل" else "Add all outer boundaries",
            color = Color.LightGray,
            fontSize = 11.sp,
            modifier = Modifier.padding(top = 110.dp)
        )
    } else if (levelId.startsWith("algebra_")) {
        // Balance Scale Illustration
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2
            val cy = size.height * 0.6f

            // Stand
            drawLine(Color.Gray, Offset(cx, cy), Offset(cx, cy + 40.dp.toPx()), strokeWidth = 6.dp.toPx())
            drawLine(Color.Gray, Offset(cx - 30.dp.toPx(), cy + 40.dp.toPx()), Offset(cx + 30.dp.toPx(), cy + 40.dp.toPx()), strokeWidth = 8.dp.toPx())

            // Beam
            drawLine(Color(0xFF38BDF8), Offset(cx - 60.dp.toPx(), cy), Offset(cx + 60.dp.toPx(), cy), strokeWidth = 6.dp.toPx())

            // Left dish
            drawLine(Color.LightGray, Offset(cx - 60.dp.toPx(), cy), Offset(cx - 60.dp.toPx(), cy + 20.dp.toPx()), strokeWidth = 3.dp.toPx())
            drawArc(
                color = Color(0xFF38BDF8),
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(cx - 75.dp.toPx(), cy + 15.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(30.dp.toPx(), 15.dp.toPx())
            )

            // Right dish
            drawLine(Color.LightGray, Offset(cx + 60.dp.toPx(), cy), Offset(cx + 60.dp.toPx(), cy + 20.dp.toPx()), strokeWidth = 3.dp.toPx())
            drawArc(
                color = Color(0xFF38BDF8),
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(cx + 45.dp.toPx(), cy + 15.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(30.dp.toPx(), 15.dp.toPx())
            )
        }
    } else {
        // Print beautiful text hint representation for general operations
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = if (isPersian) hintFa else hintEn,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF818CF8),
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}

// -----------------------------------------------------------------
// SCREEN 3: GAME / PLAY QUEST SCREEN
// -----------------------------------------------------------------
@Composable
fun PlayScreen(
    isPersian: Boolean,
    viewModel: GameViewModel
) {
    val questions = viewModel.getSelectedLevelQuestions()
    val currentIndex = viewModel.activeQuestionIndex
    val isFinished = viewModel.isLevelPlayFinished

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "No questions found.", color = Color.White)
        }
        return
    }

    if (isFinished) {
        // Score Finish Screen
        PlayFinishedLayout(isPersian = isPersian, viewModel = viewModel)
    } else {
        val currentQuestion = questions[currentIndex]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Question index
                Text(
                    text = Trans.get("question", isPersian) + " " +
                            LocalizationUtils.formatNumber(currentIndex + 1, isPersian) + "/" +
                            LocalizationUtils.formatNumber(questions.size, isPersian),
                    color = Color(0xFF38BDF8),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                // Current Score Tally
                Text(
                    text = Trans.get("score", isPersian) + ": " + LocalizationUtils.formatNumber(viewModel.correctAnswersCount, isPersian),
                    color = Color(0xFF10B981),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Progress bar
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                color = Color(0xFF38BDF8),
                trackColor = Color.DarkGray,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Graphic canvas illustration for the question if available
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF1E293B).copy(alpha = 0.5f))
                    .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                QuestionGraphicVisualizer(
                    graphicType = currentQuestion.graphicType,
                    isPersian = isPersian
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Question Text Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = if (isPersian) currentQuestion.questionFa else currentQuestion.questionEn,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 28.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Multiple Choice Options
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                currentQuestion.options.forEach { option ->
                    val isSelected = viewModel.selectedAnswerOption == option
                    val isCorrectAnswer = option == currentQuestion.correctAnswer
                    val checked = viewModel.answerChecked

                    val buttonColor = when {
                        checked && isSelected && isCorrectAnswer -> Color(0xFF10B981) // Correct Selected
                        checked && isSelected && !isCorrectAnswer -> Color(0xFFEF4444) // Incorrect Selected
                        checked && isCorrectAnswer -> Color(0xFF10B981) // Correct Highlight
                        isSelected -> Color(0xFF38BDF8) // Normal Selection
                        else -> Color(0xFF1E293B) // Unselected
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (!checked) {
                                    viewModel.checkAnswer(option)
                                }
                            }
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) Color(0xFF38BDF8) else Color.Gray.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(12.dp)
                            ),
                        colors = CardDefaults.cardColors(containerColor = buttonColor),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = LocalizationUtils.formatString(option, isPersian),
                                style = TextStyle(
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )

                            if (checked) {
                                when {
                                    isCorrectAnswer -> {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = Color.White
                                        )
                                    }
                                    isSelected && !isCorrectAnswer -> {
                                        Icon(
                                            imageVector = Icons.Default.Cancel,
                                            contentDescription = "Incorrect",
                                            tint = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Explanation box on checked
            if (viewModel.answerChecked) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B).copy(alpha = 0.8f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (viewModel.answerIsCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                contentDescription = null,
                                tint = if (viewModel.answerIsCorrect) Color(0xFF10B981) else Color(0xFFEF4444)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (viewModel.answerIsCorrect) Trans.get("correct", isPersian) else Trans.get("incorrect", isPersian),
                                fontWeight = FontWeight.Bold,
                                color = if (viewModel.answerIsCorrect) Color(0xFF10B981) else Color(0xFFEF4444),
                                fontSize = 14.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = Trans.get("explanation", isPersian) + ": " + (if (isPersian) currentQuestion.explanationFa else currentQuestion.explanationEn),
                            fontSize = 13.sp,
                            color = Color.LightGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Continue button
                Button(
                    onClick = { viewModel.nextQuestionOrFinish() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = if (currentIndex < questions.size - 1) Trans.get("next", isPersian) else Trans.get("finish", isPersian),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

// Question graphic drawings
@Composable
fun QuestionGraphicVisualizer(graphicType: String, isPersian: Boolean) {
    when (graphicType) {
        "SHAPE_TRIANGLE" -> {
            Canvas(modifier = Modifier.size(100.dp)) {
                val triPath = Path().apply {
                    moveTo(size.width * 0.5f, size.height * 0.15f)
                    lineTo(size.width * 0.15f, size.height * 0.85f)
                    lineTo(size.width * 0.85f, size.height * 0.85f)
                    close()
                }
                drawPath(triPath, Color(0xFF38BDF8), style = Stroke(width = 3.dp.toPx()))
            }
        }
        "SHAPE_SQUARE" -> {
            Canvas(modifier = Modifier.size(80.dp)) {
                drawRect(
                    color = Color(0xFF34D399),
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        }
        "SHAPE_CIRCLE" -> {
            Canvas(modifier = Modifier.size(80.dp)) {
                drawCircle(
                    color = Color(0xFFF472B6),
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        }
        "SCALE_BALANCE" -> {
            Canvas(modifier = Modifier.size(120.dp, 80.dp)) {
                val cx = size.width / 2
                val cy = size.height * 0.6f
                drawLine(Color.Gray, Offset(cx, cy), Offset(cx, cy + 20.dp.toPx()), strokeWidth = 4.dp.toPx())
                drawLine(Color(0xFF38BDF8), Offset(cx - 40.dp.toPx(), cy), Offset(cx + 40.dp.toPx(), cy), strokeWidth = 4.dp.toPx())
            }
        }
        "SEQUENCE" -> {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(4) { index ->
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF818CF8)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = LocalizationUtils.formatNumber(index + 1, isPersian),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (index < 3) {
                        Icon(imageVector = Icons.Default.ArrowForward, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
        else -> {
            // BASIC graphic
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                repeat(3) {
                    Icon(
                        imageVector = Icons.Default.Calculate,
                        contentDescription = null,
                        tint = Color(0xFF38BDF8).copy(alpha = 0.7f),
                        modifier = Modifier.size(42.dp)
                    )
                }
            }
        }
    }
}

// Play Finished / Level passed rewards display
@Composable
fun PlayFinishedLayout(
    isPersian: Boolean,
    viewModel: GameViewModel
) {
    val count = viewModel.correctAnswersCount
    val passed = count >= 3

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Trophy/Medal Icon
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(if (passed) Color(0xFFFBBF24).copy(alpha = 0.15f) else Color.DarkGray.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (passed) Icons.Default.EmojiEvents else Icons.Default.SentimentDissatisfied,
                    contentDescription = null,
                    tint = if (passed) Color(0xFFFBBF24) else Color.Gray,
                    modifier = Modifier.size(54.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Title
            Text(
                text = if (passed) Trans.get("passed", isPersian) else Trans.get("failed", isPersian),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (passed) Color(0xFF10B981) else Color(0xFFEF4444)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Perfect Score Banner
            if (count == 5) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFBBF24).copy(alpha = 0.2f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = Trans.get("perfect_score", isPersian),
                        color = Color(0xFFFBBF24),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Stats Tally List
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F172A))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Answers
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = Trans.get("correct_count", isPersian), color = Color.Gray, fontSize = 14.sp)
                    Text(
                        text = LocalizationUtils.formatString("$count/5", isPersian),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                // Coins
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = Trans.get("earned_coins", isPersian), color = Color.Gray, fontSize = 14.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.MonetizationOn, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = LocalizationUtils.formatString("+${viewModel.earnedCoinsInLevel}", isPersian),
                            color = Color(0xFFFBBF24),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }

                // XP
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = Trans.get("earned_xp", isPersian), color = Color.Gray, fontSize = 14.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = LocalizationUtils.formatString("+${viewModel.earnedXpInLevel}", isPersian),
                            color = Color(0xFF10B981),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Done/Back button
            Button(
                onClick = { viewModel.currentScreen = Screen.Dashboard },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38BDF8)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = Trans.get("continue_btn", isPersian),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}

// -----------------------------------------------------------------
// SCREEN 4: OFFLINE SIMULATED LEADERBOARD
// -----------------------------------------------------------------
data class LeaderboardPlayer(
    val rank: Int,
    val nameEn: String,
    val nameFa: String,
    val xp: Int,
    val rankTitleEn: String,
    val rankTitleFa: String,
    val isUser: Boolean = false
)

@Composable
fun LeaderboardScreen(
    isPersian: Boolean,
    playerXp: Int
) {
    // Generate active dynamic local mathematicians list + inject player based on their actual database XP!
    val localMathletes = listOf(
        LeaderboardPlayer(1, "Maryam Mirzakhani", "مریم میرزاخانی", 1450, "Fields Medalist", "مدال فیلدز"),
        LeaderboardPlayer(2, "Muhammad Al-Khwarizmi", "محمد خوارزمی", 1120, "Father of Algebra", "پدر علم جبر"),
        LeaderboardPlayer(3, "Omar Khayyam", "عمر خیام", 890, "Equations Thinker", "طراح معادلات خیام"),
        LeaderboardPlayer(4, "Alan Turing", "آلن تورینگ", 650, "Enigma Decoder", "رمزنگار انیگما"),
        LeaderboardPlayer(5, "Ada Lovelace", "آدا لاولیس", 410, "First Programmer", "اولین برنامه‌نویس تاریخ")
    )

    val playerLeaderboardItem = LeaderboardPlayer(
        rank = 0, // Calculated dynamically
        nameEn = "You (Player)",
        nameFa = "شما (ریاضی‌یار)",
        xp = playerXp,
        rankTitleEn = "Active Competitor",
        rankTitleFa = "رقابت‌کننده پویا",
        isUser = true
    )

    // Merge and sort based on XP!
    val mergedList = (localMathletes + playerLeaderboardItem)
        .sortedByDescending { it.xp }
        .mapIndexed { index, player -> player.copy(rank = index + 1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Leaderboard Title
        Text(
            text = Trans.get("leaderboard", isPersian),
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        )
        Text(
            text = if (isPersian) "رقابت سالم آفلاین با مشاهیر علم ریاضیات" else "Healthy offline challenge with math legends",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(mergedList) { player ->
                val cardColor = if (player.isUser) Color(0xFF1E1B4B) else Color(0xFF1E293B)
                val borderColor = if (player.isUser) Color(0xFF38BDF8) else Color.Transparent

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = cardColor),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Rank Badge
                            val rankColor = when (player.rank) {
                                1 -> Color(0xFFFBBF24) // Gold
                                2 -> Color(0xFF94A3B8) // Silver
                                3 -> Color(0xFFB45309) // Bronze
                                else -> Color.Gray
                            }

                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(rankColor.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = LocalizationUtils.formatNumber(player.rank, isPersian),
                                    fontWeight = FontWeight.ExtraBold,
                                    color = rankColor,
                                    fontSize = 14.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            // Name and Scientific Rank Description
                            Column {
                                Text(
                                    text = if (isPersian) player.nameFa else player.nameEn,
                                    fontWeight = FontWeight.Bold,
                                    color = if (player.isUser) Color(0xFF38BDF8) else Color.White,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = if (isPersian) player.rankTitleFa else player.rankTitleEn,
                                    fontSize = 11.sp,
                                    color = Color.Gray
                                )
                            }
                        }

                        // Score Pill
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White.copy(alpha = 0.05f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = LocalizationUtils.formatString("${player.xp} XP", isPersian),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = Color(0xFF10B981)
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------
// SCREEN 5: USER PROFILE & SETTINGS SCREEN
// -----------------------------------------------------------------
@Composable
fun ProfileScreen(
    isPersian: Boolean,
    stats: UserStats?,
    levels: List<LevelProgress>,
    onReset: () -> Unit
) {
    val currentStats = stats ?: UserStats()
    val completedLevelsCount = levels.count { it.completed }
    val totalStars = levels.sumOf { it.stars }

    var showResetDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Title
        Text(
            text = Trans.get("profile", isPersian),
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            ),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Player Info Hero Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Avatar representation (Clean, modern shape)
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF38BDF8).copy(alpha = 0.15f))
                        .border(2.dp, Color(0xFF38BDF8), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = "Avatar",
                        tint = Color(0xFF38BDF8),
                        modifier = Modifier.size(48.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Name
                Text(
                    text = if (isPersian) "ریاضیار قهرمان" else "Hero Mathlete",
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Creator attribution shown inside Profile details!
                Text(
                    text = Trans.get("created_by", isPersian),
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = Color(0xFF38BDF8),
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Academic Title Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF10B981).copy(alpha = 0.15f))
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = if (isPersian) currentStats.currentLevelRankFa else currentStats.currentLevelRankEn,
                        color = Color(0xFF10B981),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Stats Section Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = Trans.get("total_stats", isPersian),
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Completed Quests
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.TaskAlt, contentDescription = null, tint = Color(0xFF38BDF8), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isPersian) "ماموریت‌های تمام شده" else "Completed Quests", color = Color.LightGray)
                    }
                    Text(
                        text = LocalizationUtils.formatString("$completedLevelsCount/12", isPersian),
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Total Stars Earned
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isPersian) "ستاره‌های دریافت شده" else "Total Stars", color = Color.LightGray)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = LocalizationUtils.formatNumber(totalStars, isPersian),
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(14.dp))
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Total Coins
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.MonetizationOn, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isPersian) "کل سکه‌ها" else "Total Coins", color = Color.LightGray)
                    }
                    Text(
                        text = LocalizationUtils.formatNumber(currentStats.coins, isPersian),
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Total XP
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isPersian) "کل امتیازهای تجربی" else "Total XP", color = Color.LightGray)
                    }
                    Text(
                        text = LocalizationUtils.formatString("${currentStats.xp} XP", isPersian),
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Reset game progress settings section
        OutlinedButton(
            onClick = { showResetDialog = true },
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444)),
            border = BorderStroke(1.dp, Color(0xFFEF4444)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset")
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = Trans.get("reset", isPersian), fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Developer attribution details inside Settings page
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A).copy(alpha = 0.6f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isPersian) "این برنامه ۱۰۰٪ رایگان و آفلاین است" else "This app is 100% free & offline",
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = if (isPersian) "طراحی و توسعه یافته برای رشد علمی دانش‌آموزان" else "Designed & developed for children's math growth",
                    color = Color.Gray,
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp)
                )
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = Trans.get("reset", isPersian),
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = Trans.get("reset_warn", isPersian),
                    color = Color.LightGray
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onReset()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))
                ) {
                    Text(text = if (isPersian) "بله، شروع مجدد" else "Yes, Reset", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(text = Trans.get("cancel", isPersian), color = Color.Gray)
                }
            },
            containerColor = Color(0xFF1E293B),
            textContentColor = Color.White,
            titleContentColor = Color.White
        )
    }
}
