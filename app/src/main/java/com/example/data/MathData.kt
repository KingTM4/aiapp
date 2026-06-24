package com.example.data

data class LessonData(
    val titleEn: String,
    val titleFa: String,
    val textEn: String,
    val textFa: String,
    val visualHintEn: String,
    val visualHintFa: String,
    val exampleEn: String,
    val exampleFa: String
)

data class MathQuestion(
    val id: Int,
    val questionEn: String,
    val questionFa: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanationEn: String,
    val explanationFa: String,
    val graphicType: String = "BASIC" // "BASIC", "SHAPE_TRIANGLE", "SHAPE_SQUARE", "SHAPE_CIRCLE", "SCALE_BALANCE", "SEQUENCE"
)

object MathData {

    val lessons = mapOf(
        "add_sub_1" to LessonData(
            titleEn = "Forest Addition (1-10)",
            titleFa = "جمع جنگل (۱ تا ۱۰)",
            textEn = "Adding means joining two groups together to make a larger group! Imagine counting fruits in the forest. If you have 3 apples and find 2 more, you put them in one basket and count them all.",
            textFa = "جمع یعنی گذاشتن دو یا چند چیز در کنار هم برای ساختن یک دسته بزرگتر! تصور کن در جنگل هستی و میخواهی میوه‌ها را بشماری. اگر ۳ سیب داری و ۲ سیب دیگر پیدا می‌کنی، همه را در یک سبد می‌گذاری و با هم می‌شماری.",
            visualHintEn = "🍎🍎🍎  +  🍎🍎  =  🍎🍎🍎🍎🍎",
            visualHintFa = "🍎🍎🍎  +  🍎🍎  =  🍎🍎🍎🍎🍎",
            exampleEn = "3 + 2 = 5",
            exampleFa = "۳ + ۲ = ۵"
        ),
        "add_sub_2" to LessonData(
            titleEn = "Mountain Double Digits",
            titleFa = "دو رقمی‌های کوهستان",
            textEn = "When climbing up to larger numbers, align them by Ones (right) and Tens (left). Always add or subtract the Ones first, then move on to the Tens. This makes adding double digits super easy!",
            textFa = "هنگام بالا رفتن از صخره‌های اعداد بزرگتر، آن‌ها را به ستون‌های یکان (سمت راست) و دهگان (سمت چپ) مرتب کن. همیشه اول ستون یکان را جمع یا تفریق کن و سپس سراغ دهگان برو. اینطوری کار خیلی ساده می‌شود!",
            visualHintEn = "  Tens Ones\n   2     3\n+  1     2\n  ---------\n   3     5",
            visualHintFa = "  دهگان  یکان\n   ۲      ۳\n+  ۱      ۲\n  ---------\n   ۳      ۵",
            exampleEn = "23 + 12 = 35",
            exampleFa = "۲۳ + ۱۲ = ۳۵"
        ),
        "add_sub_3" to LessonData(
            titleEn = "Chasing the Missing Math",
            titleFa = "شکار مجهول‌های تفریق",
            textEn = "Subtraction is like eating cookies. If you start with 8 cookies and eat 3, how many remain? 8 - 3 = 5! Sometimes, you want to find the missing piece: 5 + ? = 8. That missing number is 3!",
            textFa = "تفریق مثل خوردن کلوچه است. اگر با ۸ کلوچه شروع کنی و ۳ تا را بخوری، چندتا باقی می‌ماند؟ ۵ = ۳ - ۸! بعضی وقت‌ها می‌خواهیم مجهول را شکار کنیم: ۸ = ؟ + ۵. آن عدد مجهول ۳ است!",
            visualHintEn = "🍪🍪🍪🍪🍪🍪🍪🍪 - 🍪🍪🍪 = 🍪🍪🍪🍪🍪",
            visualHintFa = "🍪🍪🍪🍪🍪🍪🍪🍪 - 🍪🍪🍪 = 🍪🍪🍪🍪🍪",
            exampleEn = "8 - 3 = 5  |  5 + [3] = 8",
            exampleFa = "۸ - ۳ = ۵  |  ۵ + [۳] = ۸"
        ),
        "mul_div_1" to LessonData(
            titleEn = "Multiplication Meadow",
            titleFa = "دشت ضرب مقدماتی",
            textEn = "Multiplication is a fast way of doing repeated addition! 3 × 4 means '3 groups of 4'. Instead of writing 4 + 4 + 4, you can just multiply: 3 × 4 = 12!",
            textFa = "ضرب راهی سریع برای انجام چندبار جمع کردن متوالی است! مثلاً ۴ × ۳ یعنی «۳ دستهٔ ۴ تایی». به جای اینکه بنویسی ۴ + ۴ + ۴، می‌توانی خیلی راحت ضرب کنی: ۱۲ = ۴ × ۳!",
            visualHintEn = "Group 1: ⭐️⭐️⭐️⭐️\nGroup 2: ⭐️⭐️⭐️⭐️\nGroup 3: ⭐️⭐️⭐️⭐️\nTotal = 12",
            visualHintFa = "دسته ۱: ⭐️⭐️⭐️⭐️\nدسته ۲: ⭐️⭐️⭐️⭐️\nدسته ۳: ⭐️⭐️⭐️⭐️\nمجموع = ۱۲",
            exampleEn = "3 × 4 = 12",
            exampleFa = "۳ × ۴ = ۱۲"
        ),
        "mul_div_2" to LessonData(
            titleEn = "Division Depot",
            titleFa = "انبار تقسیم و کسر",
            textEn = "Division is sharing fairly! If you have 12 delicious donuts and want to share them equally with 3 friends, you divide them. Each friend gets exactly 4 donuts! (12 ÷ 3 = 4)",
            textFa = "تقسیم یعنی تقسیم عادلانه و مساوی! اگر ۱۲ دونات خوشمزه داری و می‌خواهی آن‌ها را بین ۳ دوست به طور مساوی تقسیم کنی، از تقسیم استفاده می‌کنی. سهم هر دوست دقیقاً ۴ دونات می‌شود! (۴ = ۳ ÷ ۱۲)",
            visualHintEn = "🍩🍩🍩🍩 | 🍩🍩🍩🍩 | 🍩🍩🍩🍩\nShared into 3 equal columns",
            visualHintFa = "🍩🍩🍩🍩 | 🍩🍩🍩🍩 | 🍩🍩🍩🍩\nبه ۳ ستون مساوی تقسیم شد",
            exampleEn = "12 ÷ 3 = 4",
            exampleFa = "۱۲ ÷ ۳ = ۴"
        ),
        "mul_div_3" to LessonData(
            titleEn = "Mixed Operators Castle",
            titleFa = "قلعه مخلوط ضرب و تقسیم",
            textEn = "When equations get mixed, follow the Golden Order of Operations! Always perform Multiplication and Division BEFORE Addition and Subtraction. First multiply/divide, then add/subtract!",
            textFa = "وقتی در قلعه با مخلوطی از عملگرها روبرو می‌شوی، از قانون طلایی اولویت‌ها پیروی کن! همیشه ضرب و تقسیم را قبل از جمع و تفریق انجام بده. اول ضرب و تقسیم، بعد جمع و تفریق!",
            visualHintEn = "Equation: 5 + 3 × 4\nStep 1: 3 × 4 = 12\nStep 2: 5 + 12 = 17",
            visualHintFa = "عبارت: ۴ × ۳ + ۵\nمرحله اول: ۱۲ = ۴ × ۳\nمرحله دوم: ۱۷ = ۱۲ + ۵",
            exampleEn = "5 + 3 × 4 = 17",
            exampleFa = "۵ + ۳ × ۴ = ۱۷"
        ),
        "geometry_1" to LessonData(
            titleEn = "Shape Spotter (Vertices & Edges)",
            titleFa = "شکل‌یاب (گوشه‌ها و لبه‌ها)",
            textEn = "Geometry is about studying shapes! Shapes have corners (called Vertices) and straight lines (called Edges or Sides). A Triangle has 3 corners and 3 sides, while a Square has 4 corners and 4 equal sides.",
            textFa = "هندسه یعنی مطالعه و شناخت شکل‌ها! شکل‌ها دارای گوشه (رأس) و خط‌های صاف (ضلع یا لبه) هستند. یک مثلث ۳ گوشه و ۳ ضلع دارد، در حالی که یک مربع ۴ گوشه و ۴ ضلع کاملاً برابر دارد.",
            visualHintEn = "▲ (3 corners, 3 sides)\n■ (4 corners, 4 sides)\n● (0 corners, 1 curved edge)",
            visualHintFa = "▲ (۳ گوشه، ۳ ضلع)\n■ (۴ گوشه، ۴ ضلع)\n● (۰ گوشه، ۱ لبه منحنی)",
            exampleEn = "Triangle: 3 sides, 3 corners",
            exampleFa = "مثلث: ۳ ضلع، ۳ گوشه"
        ),
        "geometry_2" to LessonData(
            titleEn = "Perimeter Patrol",
            titleFa = "گشت مرزی (محیط اشکال)",
            textEn = "Perimeter is the total length of the boundary around a shape. Imagine building a fence around a yard. To find the perimeter, add the lengths of all the sides together!",
            textFa = "محیط یعنی طول کل دیواره یا مرز دور تا دور یک شکل. تصور کن می‌خواهی دور یک باغچه حصار بکشی. برای پیدا کردن محیط، باید طول تک‌تک ضلع‌های بیرونی را با هم جمع کنی!",
            visualHintEn = "Square of side 5:\nPerimeter = 5 + 5 + 5 + 5 = 20",
            visualHintFa = "مربعی به ضلع ۵:\nمحیط = ۵ + ۵ + ۵ + ۵ = ۲۰",
            exampleEn = "Perimeter of 3-4-5 Triangle = 12",
            exampleFa = "محیط مثلث با اضلاع ۳ و ۴ و ۵ = ۱۲"
        ),
        "geometry_3" to LessonData(
            titleEn = "Area Archaeologist",
            titleFa = "باستان‌شناس مساحت",
            textEn = "Area measures the actual space inside a flat shape. For a Rectangle, you can calculate the area simply by multiplying its Width by its Height! Area is represented in square units.",
            textFa = "مساحت یعنی اندازه کل فضای تخت داخل یک شکل. برای یک مستطیل، می‌توانی مساحت را به سادگی با ضرب کردن طول (عرض) در عرض (ارتفاع) به دست آوری! مساحت با واحدهای مربع بیان می‌شود.",
            visualHintEn = "Rectangle of 4 width and 3 height:\nArea = 4 × 3 = 12 squares inside",
            visualHintFa = "مستطیلی با عرض ۴ و ارتفاع ۳:\nمساحت = ۴ × ۳ = ۱۲ مربع فرضی داخل شکل",
            exampleEn = "Area = Width × Height = 12 sq units",
            exampleFa = "مساحت = طول × عرض = ۱۲ واحد مربع"
        ),
        "algebra_1" to LessonData(
            titleEn = "Missing Balance (X + A = B)",
            titleFa = "ترازوی مجهول (X + A = B)",
            textEn = "Algebra is like a weighing scale or balance. Both sides must be perfectly equal! If one side has (X + 3) blocks and the other side has 10 blocks, then X must be 7 to keep the scale balanced!",
            textFa = "جبر مثل یک ترازوی دوکفه است. هر دو کفه ترازو باید کاملاً با هم برابر باشند! اگر یک کفه شامل (۳ + X) وزنه باشد و کفه دیگر ۱۰ وزنه داشته باشد، مقدار X باید ۷ باشد تا کفه تراز بماند!",
            visualHintEn = " [ X + 3 ]  ⚖️  [ 10 ]",
            visualHintFa = " [ ۳ + X ]  ⚖️  [ ۱۰ ]",
            exampleEn = "X + 3 = 10  =>  X = 7",
            exampleFa = "X + ۳ = ۱۰  =>  X = ۷"
        ),
        "algebra_2" to LessonData(
            titleEn = "Equation Enigma (AX + B = C)",
            titleFa = "معمای معادله (AX + B = C)",
            textEn = "Two-step equations are solved like peeling an onion! First, get rid of the loose number by adding or subtracting. Next, get rid of the multiplier by dividing. E.g. 2X + 1 = 9 => 2X = 8 => X = 4!",
            textFa = "معادلات دو مرحله‌ای مثل پوست کندن پیاز حل می‌شوند! اول عدد تنها را با جمع یا تفریق معکوس حذف کن. دوم، ضریب پشت X را با تقسیم حذف کن. مثلاً: ۹ = ۱ + ۲X => ۸ = ۲X => ۴ = X!",
            visualHintEn = "2X + 1 = 9\nSubtract 1: 2X = 8\nDivide by 2: X = 4",
            visualHintFa = "۲X + ۱ = ۹\nکم کردن ۱: ۲X = ۸\nتقسیم بر ۲: X = ۴",
            exampleEn = "2X + 3 = 11  =>  X = 4",
            exampleFa = "۲X + ۳ = ۱۱  =>  X = ۴"
        ),
        "algebra_3" to LessonData(
            titleEn = "Pattern Cryptography",
            titleFa = "رمزنگاری الگوهای جبری",
            textEn = "Look closely at a sequence of numbers to decode its secret formula! Look for a constant addition or subtraction step. For example, 3, 6, 9, 12, ... grows by +3 each time. The next must be 15!",
            textFa = "با دقت به دنباله اعداد نگاه کن تا فرمول مخفی آن را رمزگشایی کنی! به دنبال گام ثابت افزایش یا کاهش بگرد. به عنوان مثال، دنباله ۳، ۶، ۹، ۱۲، ... در هر مرحله ۳ واحد رشد می‌کند. عدد بعدی ۱۵ است!",
            visualHintEn = "3 ➔ (+3) ➔ 6 ➔ (+3) ➔ 9 ➔ (+3) ➔ 12 ➔ (+3) ➔ [15]",
            visualHintFa = "۳ ➔ (+۳) ➔ ۶ ➔ (+۳) ➔ ۹ ➔ (+۳) ➔ ۱۲ ➔ (+۳) ➔ [۱۵]",
            exampleEn = "Pattern: 5, 10, 15, 20... Next is 25",
            exampleFa = "الگو: ۵، ۱۰، ۱۵، ۲۰... بعدی ۲۵ است"
        )
    )

    val questions = mapOf(
        "add_sub_1" to listOf(
            MathQuestion(1, "2 + 3 = ?", "۲ + ۳ = ؟", listOf("4", "5", "6", "7"), "5", "Count all fingers: 2 on one hand and 3 on the other. Together they make 5!", "انگشتانت را بشمار: ۲ تا روی یک دست و ۳ تا روی دست دیگر. با هم می‌شوند ۵!"),
            MathQuestion(2, "4 + 1 = ?", "۴ + ۱ = ؟", listOf("3", "5", "6", "4"), "5", "Adding 1 to any number gives the next immediate counting number.", "اضافه کردن ۱ به هر عدد، عدد بلافاصله بعدی را به ما می‌دهد."),
            MathQuestion(3, "5 + 3 = ?", "۵ + ۳ = ؟", listOf("7", "8", "9", "10"), "8", "Start at 5, and count up 3 times: 6, 7, 8.", "از ۵ شروع کن و ۳ تا به جلو بشمار: ۶، ۷، ۸."),
            MathQuestion(4, "6 + 2 = ?", "۶ + ۲ = ؟", listOf("7", "8", "9", "6"), "8", "6 items plus 2 items equals 8 items total.", "۶ تا چیز به علاوه ۲ تا چیز دیگر جمعاً می‌شود ۸ تا."),
            MathQuestion(5, "7 + 3 = ?", "۷ + ۳ = ؟", listOf("9", "10", "11", "12"), "10", "7 plus 3 is a friendly number pair that adds up to 10!", "۷ و ۳ جفت رفیق و سازگار هستند که مجموعشان دقیقاً ۱۰ می‌شود!")
        ),
        "add_sub_2" to listOf(
            MathQuestion(1, "15 + 12 = ?", "۱۵ + ۱۲ = ؟", listOf("25", "27", "29", "30"), "27", "Add Ones: 5 + 2 = 7. Add Tens: 1 + 1 = 2. Total is 27.", "یکان‌ها را جمع کن: ۷ = ۲ + ۵. دهگان‌ها را جمع کن: ۲ = ۱ + ۱. مجموع می‌شود ۲۷."),
            MathQuestion(2, "34 + 21 = ?", "۳۴ + ۲۱ = ؟", listOf("45", "55", "65", "54"), "55", "4 + 1 = 5 (Ones), 3 + 2 = 5 (Tens). Result is 55.", "یکان: ۵ = ۱ + ۴. دهگان: ۵ = ۲ + ۳. نتیجه ۵۵ است."),
            MathQuestion(3, "45 - 13 = ?", "۴۵ - ۱۳ = ؟", listOf("32", "22", "35", "38"), "32", "Subtract Ones: 5 - 3 = 2. Tens: 4 - 1 = 3. Result is 32.", "تفریق یکان: ۲ = ۳ - ۵. دهگان: ۳ = ۱ - ۴. نتیجه ۳۲ است."),
            MathQuestion(4, "58 - 24 = ?", "۵۸ - ۲۴ = ؟", listOf("32", "34", "38", "44"), "34", "8 - 4 = 4 (Ones), 5 - 2 = 3 (Tens). Result is 34.", "یکان: ۴ = ۴ - ۸. دهگان: ۳ = ۲ - ۵. نتیجه ۳۴ است."),
            MathQuestion(5, "27 + 32 = ?", "۲۷ + ۳۲ = ؟", listOf("59", "60", "49", "57"), "59", "7 + 2 = 9 (Ones), 2 + 3 = 5 (Tens). Result is 59.", "یکان: ۹ = ۲ + ۷. دهگان: ۵ = ۳ + ۲. نتیجه ۵۹ است.")
        ),
        "add_sub_3" to listOf(
            MathQuestion(1, "18 - 9 = ?", "۱۸ - ۹ = ؟", listOf("8", "9", "10", "11"), "9", "9 + 9 = 18. So 18 - 9 = 9.", "چون ۹ + ۹ می‌شود ۱۸، پس ۹ = ۹ - ۱۸."),
            MathQuestion(2, "25 - 12 = ?", "۲۵ - ۱۲ = ؟", listOf("11", "12", "13", "14"), "13", "Subtracting 12 from 25 leaves 13.", "کم کردن ۱۲ از ۲۵، ۱۳ را باقی می‌گذارد."),
            MathQuestion(3, "50 - 25 = ?", "۵۰ - ۲۵ = ؟", listOf("15", "20", "25", "30"), "25", "25 is exactly half of 50!", "عدد ۲۵ دقیقاً نصف ۵۰ است!"),
            MathQuestion(4, "99 - 45 = ?", "۹۹ - ۴۵ = ؟", listOf("44", "54", "64", "55"), "54", "9-5 = 4, 9-4 = 5. Result is 54.", "۹ منهای ۵ می‌شود ۴، و ۹ منهای ۴ می‌شود ۵. نتیجه ۵۴."),
            MathQuestion(5, "84 - 39 = ?", "۸۴ - ۳۹ = ؟", listOf("43", "45", "55", "35"), "45", "Borrow 1 Ten: 14 - 9 = 5. 7 Tens - 3 Tens = 4. Result is 45.", "یک دهگان قرض بگیر: ۵ = ۹ - ۱۴. دهگان باقی‌مانده: ۴ = ۳ - ۷. نتیجه ۴۵ است.")
        ),
        "mul_div_1" to listOf(
            MathQuestion(1, "2 × 4 = ?", "۲ × ۴ = ؟", listOf("6", "8", "10", "12"), "8", "Two groups of 4: 4 + 4 = 8.", "دو دستهٔ چهارتایی: ۸ = ۴ + ۴."),
            MathQuestion(2, "3 × 5 = ?", "۳ × ۵ = ؟", listOf("10", "12", "15", "20"), "15", "Three groups of 5: 5 + 5 + 5 = 15.", "سه دستهٔ پنج‌تایی: ۱۵ = ۵ + ۵ + ۵."),
            MathQuestion(3, "4 × 3 = ?", "۴ × ۳ = ؟", listOf("12", "16", "8", "10"), "12", "Four groups of 3: 3 + 3 + 3 + 3 = 12.", "چهار دستهٔ سه‌تایی: ۱۲ = ۳ + ۳ + ۳ + ۳."),
            MathQuestion(4, "5 × 5 = ?", "۵ × ۵ = ؟", listOf("20", "25", "30", "35"), "25", "Five groups of 5: 5, 10, 15, 20, 25!", "پنج دستهٔ پنج‌تایی: ۵، ۱۰، ۱۵، ۲۰، ۲۵!"),
            MathQuestion(5, "6 × 2 = ?", "۶ × ۲ = ؟", listOf("10", "12", "14", "16"), "12", "Six groups of 2: 2, 4, 6, 8, 10, 12.", "شش دستهٔ دوتایی: ۲، ۴، ۶، ۸، ۱۰، ۱۲.")
        ),
        "mul_div_2" to listOf(
            MathQuestion(1, "10 ÷ 2 = ?", "۱۰ ÷ ۲ = ؟", listOf("3", "4", "5", "6"), "5", "Share 10 items into 2 equal groups. Each gets 5.", "۱۰ تا چیز را بین ۲ گروه مساوی تقسیم کن. به هر گروه ۵ تا می‌رسد."),
            MathQuestion(2, "12 ÷ 4 = ?", "۱۲ ÷ ۴ = ؟", listOf("2", "3", "4", "5"), "3", "Because 3 × 4 = 12, then 12 ÷ 4 = 3.", "چون ۱۲ = ۴ × ۳، پس ۳ = ۴ ÷ ۱۲."),
            MathQuestion(3, "15 ÷ 3 = ?", "۱۵ ÷ ۳ = ؟", listOf("4", "5", "6", "3"), "5", "15 shared among 3 friends is 5 each.", "۱۵ تا شیرینی بین ۳ دوست، به هر کدام ۵ تا می‌رسد."),
            MathQuestion(4, "20 ÷ 5 = ?", "۲۰ ÷ ۵ = ؟", listOf("3", "4", "5", "6"), "4", "Count by 5s to 20: 5, 10, 15, 20. That is 4 steps!", "۵ تا ۵ تا تا ۲۰ بشمار: ۵، ۱۰، ۱۵، ۲۰. این شد ۴ گام!"),
            MathQuestion(5, "18 ÷ 6 = ?", "۱۸ ÷ ۶ = ؟", listOf("2", "3", "4", "6"), "3", "6 × 3 = 18. So 18 ÷ 6 = 3.", "چون ۱۸ = ۳ × ۶. پس ۳ = ۶ ÷ ۱۸.")
        ),
        "mul_div_3" to listOf(
            MathQuestion(1, "3 × 6 + 2 = ?", "۳ × ۶ + ۲ = ؟", listOf("20", "24", "11", "18"), "20", "First multiply: 3 × 6 = 18. Then add 2: 18 + 2 = 20.", "اول ضرب کن: ۱۸ = ۶ × ۳. سپس ۲ تا جمع کن: ۲۰ = ۲ + ۱۸."),
            MathQuestion(2, "24 ÷ 4 - 2 = ?", "۲۴ ÷ ۴ - ۲ = ؟", listOf("4", "6", "8", "2"), "4", "First divide: 24 ÷ 4 = 6. Then subtract 2: 6 - 2 = 4.", "اول تقسیم کن: ۶ = ۴ ÷ ۲۴. سپس ۲ تا کم کن: ۴ = ۲ - ۶."),
            MathQuestion(3, "5 + 4 × 2 = ?", "۵ + ۴ × ۲ = ؟", listOf("18", "13", "11", "15"), "13", "First multiply: 4 × 2 = 8. Then add 5: 5 + 8 = 13. Do NOT add 5+4 first!", "اول ضرب کن: ۸ = ۲ × ۴. سپس ۵ تا اضافه کن: ۱۳ = ۸ + ۵. اول ۵+۴ را جمع نکنیا!"),
            MathQuestion(4, "10 - 6 ÷ 2 = ?", "۱۰ - ۶ ÷ ۲ = ؟", listOf("2", "7", "8", "4"), "7", "First divide: 6 ÷ 2 = 3. Then subtract: 10 - 3 = 7.", "اول تقسیم کن: ۳ = ۲ ÷ ۶. سپس تفریق کن: ۷ = ۳ - ۱۰."),
            MathQuestion(5, "3 × 4 ÷ 2 = ?", "۳ × ۴ ÷ ۲ = ?", listOf("4", "5", "6", "12"), "6", "Left to right: 3 × 4 = 12. Then 12 ÷ 2 = 6.", "از چپ به راست: ۱۲ = ۴ × ۳. سپس ۶ = ۲ ÷ ۱۲.")
        ),
        "geometry_1" to listOf(
            MathQuestion(1, "How many corners (vertices) does a triangle have?", "یک مثلث چند گوشه (رأس) دارد؟", listOf("2", "3", "4", "5"), "3", "A triangle has 3 sides and 3 corners (vertices).", "یک مثلث ۳ ضلع و ۳ گوشه (رأس) دارد.", "SHAPE_TRIANGLE"),
            MathQuestion(2, "Which shape has 4 equal sides and 4 corners?", "کدام شکل دارای ۴ ضلع برابر و ۴ گوشه است؟", listOf("Triangle", "Square", "Circle", "Pentagon"), "Square", "A square is special because all 4 sides are exactly equal in length.", "مربع شکل ویژه‌ای است چون هر ۴ ضلع آن کاملاً با هم هم‌اندازه‌اند.", "SHAPE_SQUARE"),
            MathQuestion(3, "How many corners does a circle have?", "یک دایره چند گوشه دارد؟", listOf("0", "1", "2", "4"), "0", "A circle is perfectly round and has zero corners!", "دایره کاملاً گرد است و هیچ گوشه‌ای ندارد!", "SHAPE_CIRCLE"),
            MathQuestion(4, "How many sides (edges) does a pentagon have?", "یک پنج‌ضلعی چند ضلع (لبه) دارد؟", listOf("4", "5", "6", "8"), "5", "Penta- means 5! A pentagon has 5 sides.", "پنتا یعنی ۵! یک پنج‌ضلعی دارای ۵ ضلع است.", "BASIC"),
            MathQuestion(5, "Which shape looks like a stretched circle?", "کدام شکل شبیه به یک دایره کشیده‌شده است؟", listOf("Square", "Oval", "Triangle", "Cube"), "Oval", "An oval (or ellipse) looks like a flattened or stretched circle.", "یک بیضی شبیه به یک دایره تخت یا کشیده شده به نظر می‌آید.", "BASIC")
        ),
        "geometry_2" to listOf(
            MathQuestion(1, "What is the perimeter of a triangle with sides 3cm, 4cm, and 5cm?", "محیط مثلثی با اضلاع ۳، ۴ و ۵ سانتی‌متر چقدر است؟", listOf("10", "11", "12", "14"), "12", "Add sides: 3 + 4 + 5 = 12cm.", "اضلاع را جمع کن: ۱۲ = ۵ + ۴ + ۳ سانتی‌متر.", "SHAPE_TRIANGLE"),
            MathQuestion(2, "A square has a side length of 6cm. What is its perimeter?", "مربعی به طول ضلع ۶ سانتی‌متر داریم. محیط آن چقدر است؟", listOf("12", "18", "24", "36"), "24", "A square has 4 sides: 4 × 6 = 24cm.", "یک مربع ۴ ضلع دارد: ۲۴ = ۶ × ۴ سانتی‌متر.", "SHAPE_SQUARE"),
            MathQuestion(3, "A rectangle has width 4cm and height 8cm. What is its perimeter?", "مستطیلی با عرض ۴ و طول ۸ سانتی‌متر داریم. محیط آن چقدر است؟", listOf("12", "16", "24", "32"), "24", "Perimeter = 2 × (width + height) = 2 × (4 + 8) = 2 × 12 = 24cm.", "محیط مستطیل = ۲ × (طول + عرض) = ۲ × (۸ + ۴) = ۲۴ سانتی‌متر.", "BASIC"),
            MathQuestion(4, "A regular hexagon has a side length of 5cm. What is its perimeter?", "یک شش‌ضلعی منتظم به طول ضلع ۵ سانتی‌متر داریم. محیط آن چقدر است؟", listOf("20", "25", "30", "35"), "30", "A hexagon has 6 sides: 6 × 5 = 30cm.", "یک شش‌ضلعی ۶ ضلع دارد: ۳۰ = ۵ × ۶ سانتی‌متر.", "BASIC"),
            MathQuestion(5, "An equilateral triangle has a side of 7cm. What is its perimeter?", "یک مثلث متساوی‌الاضلاع با طول ضلع ۷ سانتی‌متر داریم. محیط آن چقدر است؟", listOf("14", "21", "28", "35"), "21", "All 3 sides are equal: 3 × 7 = 21cm.", "هر ۳ ضلع با هم برابرند: ۲۱ = ۷ × ۳ سانتی‌متر.", "SHAPE_TRIANGLE")
        ),
        "geometry_3" to listOf(
            MathQuestion(1, "A rectangle has width 5cm and height 6cm. What is its area?", "مستطیلی به عرض ۵ و طول ۶ سانتی‌متر داریم. مساحت آن چقدر است؟", listOf("11", "22", "30", "36"), "30", "Area = width × height = 5 × 6 = 30 sq cm.", "مساحت = طول × عرض = ۳0 = ۶ × ۵ سانتی‌متر مربع.", "BASIC"),
            MathQuestion(2, "A square has a side length of 4cm. What is its area?", "مربعی به طول ضلع ۴ سانتی‌متر داریم. مساحت آن چقدر است؟", listOf("8", "12", "16", "20"), "16", "Area = side × side = 4 × 4 = 16 sq cm.", "مساحت مربع = یک ضلع × خودش = ۱۶ = ۴ × ۴ سانتی‌متر مربع.", "SHAPE_SQUARE"),
            MathQuestion(3, "A triangle has base 6cm and height 4cm. What is its area?", "مثلثی با قاعده ۶ و ارتفاع ۴ سانتی‌متر داریم. مساحت آن چقدر است؟", listOf("10", "12", "24", "18"), "12", "Area = (base × height) / 2 = (6 × 4) / 2 = 12 sq cm.", "مساحت مثلث = (قاعده × ارتفاع) تقسیم بر ۲ = ۱۲ = ۲ / (۴ × ۶) سانتی‌متر مربع.", "SHAPE_TRIANGLE"),
            MathQuestion(4, "A rectangle has an area of 24 and width of 4. What is its height?", "مستطیلی با مساحت ۲۴ و عرض ۴ داریم. طول (ارتفاع) آن چقدر است؟", listOf("5", "6", "8", "12"), "6", "Height = Area / Width = 24 / 4 = 6.", "طول = مساحت تقسیم بر عرض = ۶ = ۴ / ۲۴.", "BASIC"),
            MathQuestion(5, "A square has an area of 25. What is the length of one side?", "مربعی به مساحت ۲۵ داریم. طول یک ضلع آن چقدر است؟", listOf("4", "5", "6", "10"), "5", "Find a number that multiplied by itself equals 25: 5 × 5 = 25.", "عددی را پیدا کن که در خودش ضرب شود و ۲۵ شود: ۵ = یک ضلع.", "SHAPE_SQUARE")
        ),
        "algebra_1" to listOf(
            MathQuestion(1, "If X + 4 = 9, what is X?", "اگر ۹ = ۴ + X باشد، مقدار X چقدر است؟", listOf("3", "4", "5", "6"), "5", "X + 4 = 9 => X = 9 - 4 = 5.", "۵ = ۴ - ۹ = X.", "SCALE_BALANCE"),
            MathQuestion(2, "If 12 - Y = 8, what is Y?", "اگر ۸ = Y - ۱۲ باشد، مقدار Y چقدر است؟", listOf("3", "4", "5", "6"), "4", "12 - Y = 8 => Y = 12 - 8 = 4.", "۴ = ۸ - ۱۲ = Y.", "SCALE_BALANCE"),
            MathQuestion(3, "If A + A = 10, what is A?", "اگر ۱۰ = A + A باشد، مقدار A چقدر است؟", listOf("2", "5", "8", "10"), "5", "Two equal halves that make 10. 5 + 5 = 10.", "دو کفه برابر که ۱۰ می‌سازند. ۵ + ۵ = ۱۰.", "SCALE_BALANCE"),
            MathQuestion(4, "If Z - 5 = 15, what is Z?", "اگر ۱۵ = ۵ - Z باشد، مقدار Z چقدر است؟", listOf("10", "15", "20", "25"), "20", "Z = 15 + 5 = 20.", "۲۰ = ۵ + ۱۵ = Z.", "SCALE_BALANCE"),
            MathQuestion(5, "If 8 + B = 17, what is B?", "اگر ۱۷ = B + ۸ باشد، مقدار B چقدر است؟", listOf("8", "9", "10", "11"), "9", "B = 17 - 8 = 9.", "۹ = ۸ - ۱۷ = B.", "SCALE_BALANCE")
        ),
        "algebra_2" to listOf(
            MathQuestion(1, "Solve: 2X + 3 = 11. What is X?", "حل معادله: ۱۱ = ۳ + ۲X. مقدار X چقدر است؟", listOf("3", "4", "5", "6"), "4", "2X = 11 - 3 => 2X = 8 => X = 4.", "۸ = ۳ - ۱۱ => ۸ = ۲X => ۴ = ۲ / ۸ = X.", "SCALE_BALANCE"),
            MathQuestion(2, "Solve: 3Y - 2 = 13. What is Y?", "حل معادله: ۱۳ = ۲ - ۳Y. مقدار Y چقدر است؟", listOf("3", "4", "5", "6"), "5", "3Y = 13 + 2 => 3Y = 15 => Y = 5.", "۱۵ = ۲ + ۱۳ => ۱۵ = ۳Y => ۵ = ۳ / ۱۵ = Y.", "SCALE_BALANCE"),
            MathQuestion(3, "Solve: 4A + 5 = 25. What is A?", "حل معادله: ۲۵ = ۵ + ۴A. مقدار A چقدر است؟", listOf("4", "5", "6", "8"), "5", "4A = 25 - 5 => 4A = 20 => A = 5.", "۲۰ = ۵ - ۲۵ => ۲۰ = ۴A => ۵ = ۴ / ۲۰ = A.", "SCALE_BALANCE"),
            MathQuestion(4, "Solve: 2B - 10 = 0. What is B?", "حل معادله: ۰ = ۱۰ - ۲B. مقدار B چقدر است؟", listOf("4", "5", "8", "10"), "5", "2B = 10 => B = 5.", "۱۰ = ۲B => ۵ = ۲ / ۱۰ = B.", "SCALE_BALANCE"),
            MathQuestion(5, "Solve: 5X + 4 = 29. What is X?", "حل معادله: ۲۹ = ۴ + ۵X. مقدار X چقدر است?", listOf("4", "5", "6", "9"), "5", "5X = 29 - 4 => 5X = 25 => X = 5.", "۲۵ = ۴ - ۲۹ => ۲۵ = ۵X => ۵ = ۵ / ۲۵ = X.", "SCALE_BALANCE")
        ),
        "algebra_3" to listOf(
            MathQuestion(1, "What is the next number in the pattern: 3, 6, 9, 12, ...?", "عدد بعدی در الگوی مقابل چیست؟ ..., ۱۲ ، ۹ ، ۶ ، ۳", listOf("13", "14", "15", "16"), "15", "The pattern increases by adding 3 each time. 12 + 3 = 15.", "الگو با اضافه شدن ۳ در هر بار جلو می‌رود. ۱۵ = ۳ + ۱۲.", "SEQUENCE"),
            MathQuestion(2, "What is the next number in the pattern: 1, 4, 9, 16, ...?", "عدد بعدی در الگوی مقابل چیست؟ ..., ۱۶ ، ۹ ، ۴ ، ۱", listOf("20", "25", "30", "36"), "25", "These are square numbers: 1², 2², 3², 4², so next is 5² = 25.", "این‌ها اعداد مربع کامل هستند: ۱، ۴، ۹، ۱۶. بعدی مجذور ۵ است: ۲۵ = ۵ × ۵.", "SEQUENCE"),
            MathQuestion(3, "What is the missing number: 2, 5, 8, __, 14?", "عدد مجهول در الگوی مقابل چیست؟ ۱۴ ، __ ، ۸ ، ۵ ، ۲", listOf("10", "11", "12", "13"), "11", "The step is +3. 8 + 3 = 11.", "گام حرکت الگو +۳ است. ۱۱ = ۳ + ۸.", "SEQUENCE"),
            MathQuestion(4, "In the pattern 5, 10, 15, 20, ..., what is the 6th number?", "در الگوی ..., ۲۰ ، ۱۵ ، ۱۰ ، ۵، ششمین عدد چیست؟", listOf("25", "30", "35", "40"), "30", "The terms are: 5 (1st), 10 (2nd), 15 (3rd), 20 (4th), 25 (5th), 30 (6th).", "جملات الگو: ۵ (اول)، ۱۰ (دوم)، ۱۵ (سوم)، ۲۰ (چهارم)، ۲۵ (پنجم)، ۳۰ (ششم).", "SEQUENCE"),
            MathQuestion(5, "What is the next number in the pattern: 20, 17, 14, 11, ...?", "عدد بعدی در الگوی مقابل چیست؟ ..., ۱۱ ، ۱۴ ، ۱۷ ، ۲۰", listOf("8", "9", "10", "7"), "8", "The pattern decreases by 3 each time. 11 - 3 = 8.", "الگو با کم شدن ۳ تا در هر بار جلو می‌رود. ۸ = ۳ - ۱۱.", "SEQUENCE")
        )
    )
}
