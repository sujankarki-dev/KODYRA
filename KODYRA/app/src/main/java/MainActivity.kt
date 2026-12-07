package com.sujan.kodyra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF15171C)
private val SurfaceColor = Color(0xFF20232B)
private val Purple = Color(0xFF8B7CFF)
private val White = Color(0xFFF5F5F7)
private val Gray = Color(0xFF9297A3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KodyraApp()
        }
    }
}

@Composable
fun KodyraApp() {
    var showLearningScreen by remember { mutableStateOf(false) }
    var selectedLesson by remember { mutableIntStateOf(-1) }

    BackHandler(enabled = showLearningScreen) {
        if (selectedLesson != -1) {
            selectedLesson = -1
        } else {
            showLearningScreen = false
        }
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            if (showLearningScreen) {
                PythonLearningScreen(
                    selectedLesson = selectedLesson,
                    onBack = {
                        if (selectedLesson != -1) {
                            selectedLesson = -1
                        } else {
                            showLearningScreen = false
                        }
                    },
                    onLessonClick = { lesson ->
                        selectedLesson = lesson
                    }
                )
            } else {
                HomeScreen(
                    onStartLearning = {
                        showLearningScreen = true
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    onStartLearning: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(top = 32.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Purple, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "K",
                    color = White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "KODYRA",
                    color = White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "AI CODING COMPANION",
                    color = Gray,
                    fontSize = 9.sp,
                    letterSpacing = 1.5.sp
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "LEARN. CODE. EVOLVE.",
                color = Purple,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Text(
                text = "Your coding journey\nstarts here.",
                color = White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 39.sp
            )

            Text(
                text = "Learn programming through interactive lessons, AI characters, and coding challenges.",
                color = Gray,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceColor
            )
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .background(
                            Purple.copy(alpha = 0.15f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🤖",
                        fontSize = 38.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "MEET ROBO",
                        color = Purple,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Text(
                        text = "Your coding mentor",
                        color = White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "\"Ready to write your first code?\"",
                        color = Gray,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceColor
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "YOUR FIRST MISSION",
                    color = Gray,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Text(
                    text = "Python Fundamentals",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Start learning the basics of programming.",
                    color = Gray,
                    fontSize = 13.sp
                )

                LinearProgressIndicator(
                    progress = { 0f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp),
                    color = Purple,
                    trackColor = Background
                )

                Text(
                    text = "0% COMPLETED",
                    color = Gray,
                    fontSize = 10.sp
                )
            }
        }

        Button(
            onClick = onStartLearning,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            )
        ) {
            Text(
                text = "Start Learning  →",
                color = White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "BUILT FOR YOUR CODING JOURNEY",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = Gray,
            fontSize = 9.sp,
            letterSpacing = 1.5.sp
        )
    }
}

@Composable
fun PythonLearningScreen(
    selectedLesson: Int,
    onBack: () -> Unit,
    onLessonClick: (Int) -> Unit
) {
    val lessonTitles = listOf(
        "Introduction to Python",
        "Variables and Data Types",
        "Input and Output",
        "If and Else",
        "Loops"
    )

    if (selectedLesson >= 0 && selectedLesson < lessonTitles.size) {
        LessonDetail(
            lessonNumber = selectedLesson,
            title = lessonTitles[selectedLesson],
            onBack = onBack
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Back", color = Purple)
            }

            Text(
                text = "Python Fundamentals",
                color = White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Choose a lesson to begin.",
                color = Gray,
                fontSize = 14.sp
            )

            lessonTitles.forEachIndexed { index, title ->
                Card(
                    onClick = { onLessonClick(index) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SurfaceColor
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(
                                    Purple.copy(alpha = 0.15f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${index + 1}",
                                color = Purple,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Text(
                            text = title,
                            color = White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "›",
                            color = Purple,
                            fontSize = 26.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LessonDetail(
    lessonNumber: Int,
    title: String,
    onBack: () -> Unit
) {
    val explanations = listOf(
        "Python is a beginner-friendly programming language. You can use it to build apps, websites, and automation.",
        "Variables store information. Python supports strings, integers, floats, and booleans.",
        "Use print() to display information and input() to receive information from the user.",
        "Use if and else to make decisions in your program.",
        "Loops repeat instructions. Python has for loops and while loops."
    )

    val codes = listOf(
        "print(\"Hello, KODYRA!\")",
        "name = \"Sujan\"\nage = 17\nprint(name)\nprint(age)",
        "name = input(\"Enter your name: \")\nprint(\"Hello\", name)",
        "age = 17\n\nif age >= 18:\n    print(\"Adult\")\nelse:\n    print(\"Minor\")",
        "for number in range(1, 6):\n    print(number)"
    )

    val outputs = listOf(
        "Hello, KODYRA!",
        "Sujan\n17",
        "Hello Sujan",
        "Minor",
        "1\n2\n3\n4\n5"
    )

    val tasks = listOf(
        "Print your name on the screen.",
        "Create a variable called country and store Nepal in it.",
        "Ask the user for their name and print a greeting.",
        "Check whether a number is positive or negative.",
        "Print numbers from 1 to 10 using a loop."
    )

    var hasRun by remember(lessonNumber) {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Back to lessons", color = Purple)
        }

        Text(
            text = "LESSON ${lessonNumber + 1}",
            color = Purple,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Text(
            text = title,
            color = White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = explanations[lessonNumber],
            color = Gray,
            fontSize = 15.sp,
            lineHeight = 23.sp
        )

        Text(
            text = "Example Code",
            color = White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceColor
            )
        ) {
            Text(
                text = codes[lessonNumber],
                modifier = Modifier.padding(18.dp),
                color = Color(0xFFB9AEFF),
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }

        Button(
            onClick = { hasRun = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            )
        ) {
            Text(
                text = "▶ Run Code",
                color = White,
                fontWeight = FontWeight.Bold
            )
        }

        if (hasRun) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF101216)
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "OUTPUT",
                        color = Purple,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = outputs[lessonNumber],
                        color = White,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )

                    Text(
                        text = "Example output only — Python is not executing yet.",
                        color = Gray,
                        fontSize = 10.sp
                    )
                }
            }
        }

        Text(
            text = "Your Challenge",
            color = White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceColor
            )
        ) {
            Text(
                text = tasks[lessonNumber],
                modifier = Modifier.padding(18.dp),
                color = Gray,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }

        Text(
            text = "Try the code in your Python editor when you're ready.",
            color = Purple,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}