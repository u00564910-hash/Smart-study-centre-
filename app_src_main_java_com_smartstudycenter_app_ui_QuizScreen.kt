package com.smartstudycenter.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartstudycenter.app.model.Chapter
import com.smartstudycenter.app.model.McqQuestion
import com.smartstudycenter.app.ui.theme.CrimsonRed
import com.smartstudycenter.app.ui.theme.EmeraldGreen
import com.smartstudycenter.app.ui.theme.RoyalBlue
import com.smartstudycenter.app.ui.theme.RoyalBlueDark
import com.smartstudycenter.app.ui.theme.SaffronGold
import com.smartstudycenter.app.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(chapter: Chapter) {
    val questions = chapter.mcqs
    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No MCQs available for this chapter yet.")
        }
        return
    }

    var currentIndex by remember(chapter) { mutableIntStateOf(0) }
    val selectedAnswers = remember(chapter) { mutableStateMapOf<Int, Int>() }
    var isSubmitted by remember(chapter) { mutableStateOf(false) }
    var elapsedSeconds by remember(chapter) { mutableIntStateOf(0) }

    LaunchedEffect(chapter, isSubmitted) {
        while (!isSubmitted) {
            delay(1000)
            elapsedSeconds++
        }
    }

    if (isSubmitted) {
        QuizResultView(
            chapter = chapter,
            questions = questions,
            selectedAnswers = selectedAnswers,
            elapsedSeconds = elapsedSeconds,
            onRetry = {
                selectedAnswers.clear()
                currentIndex = 0
                elapsedSeconds = 0
                isSubmitted = false
            }
        )
        return
    }

    val currentQuestion = questions[currentIndex]
    val chosenOption = selectedAnswers[currentQuestion.id]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top status bar: Progress + Timer
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Question ${currentIndex + 1} / ${questions.size}",
                fontWeight = FontWeight.Bold,
                color = RoyalBlueDark,
                fontSize = 15.sp
            )
            Surface(
                color = SaffronGold.copy(alpha = 0.2f),
                shape = RoundedCornerShape(50)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        tint = RoyalBlueDark,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = formatTime(elapsedSeconds),
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Question number palette (1..30)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            itemsIndexed(questions) { idx, q ->
                val answered = selectedAnswers.containsKey(q.id)
                val isCurrent = idx == currentIndex
                val bg = when {
                    isCurrent -> RoyalBlue
                    answered -> EmeraldGreen
                    else -> Color.White
                }
                val fg = if (isCurrent || answered) Color.White else RoyalBlueDark
                Surface(
                    shape = CircleShape,
                    color = bg,
                    border = if (!isCurrent && !answered) BorderStroke(1.dp, RoyalBlue.copy(alpha = 0.3f)) else null,
                    modifier = Modifier
                        .size(34.dp)
                        .clickable { currentIndex = idx }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "${idx + 1}",
                            color = fg,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Question Card
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = currentQuestion.question,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            itemsIndexed(currentQuestion.options) { optIdx, optionText ->
                val isSelected = chosenOption == optIdx
                val isCorrect = optIdx == currentQuestion.correctIndex
                val showFeedback = chosenOption != null

                val containerColor = when {
                    showFeedback && isCorrect -> EmeraldGreen.copy(alpha = 0.14f)
                    showFeedback && isSelected && !isCorrect -> CrimsonRed.copy(alpha = 0.14f)
                    isSelected -> RoyalBlue.copy(alpha = 0.12f)
                    else -> Color.White
                }
                val borderColor = when {
                    showFeedback && isCorrect -> EmeraldGreen
                    showFeedback && isSelected && !isCorrect -> CrimsonRed
                    isSelected -> RoyalBlue
                    else -> Color(0xFFE2E8F0)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedAnswers[currentQuestion.id] = optIdx },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = containerColor),
                    border = BorderStroke(1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val badgeLabel = listOf("A", "B", "C", "D").getOrElse(optIdx) { "${optIdx + 1}" }
                        Surface(
                            shape = CircleShape,
                            color = borderColor.copy(alpha = 0.2f),
                            modifier = Modifier.size(30.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = badgeLabel,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = RoyalBlueDark,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = optionText,
                            fontSize = 14.sp,
                            color = RoyalBlueDark,
                            modifier = Modifier.weight(1f)
                        )
                        if (showFeedback && isCorrect) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldGreen)
                        } else if (showFeedback && isSelected && !isCorrect) {
                            Icon(Icons.Default.Close, contentDescription = null, tint = CrimsonRed)
                        }
                    }
                }
            }

            if (chosenOption != null) {
                item {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Explanation",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = RoyalBlue
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentQuestion.explanation,
                                fontSize = 13.sp,
                                color = RoyalBlueDark
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = { if (currentIndex > 0) currentIndex-- },
                enabled = currentIndex > 0,
                modifier = Modifier.weight(1f)
            ) {
                Text("Previous")
            }

            if (currentIndex < questions.lastIndex) {
                Button(
                    onClick = { currentIndex++ },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Next")
                }
            } else {
                Button(
                    onClick = { isSubmitted = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Submit Test")
                }
            }
        }
    }
}

@Composable
private fun QuizResultView(
    chapter: Chapter,
    questions: List<McqQuestion>,
    selectedAnswers: Map<Int, Int>,
    elapsedSeconds: Int,
    onRetry: () -> Unit
) {
    val correctCount = questions.count { selectedAnswers[it.id] == it.correctIndex }
    val percentage = (correctCount * 100) / questions.size

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = RoyalBlue),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Test Completed!",
                        color = SaffronGold,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "$correctCount / ${questions.size}",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 38.sp
                    )
                    Text(
                        text = "Accuracy: $percentage% • Time: ${formatTime(elapsedSeconds)}",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = onRetry,
                        colors = ButtonDefaults.buttonColors(containerColor = SaffronGold, contentColor = RoyalBlueDark)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Retake 30 MCQs", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Text(
                text = "Answer Review — ${chapter.title}",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = RoyalBlueDark
            )
        }

        itemsIndexed(questions) { idx, q ->
            val userAns = selectedAnswers[q.id]
            val isRight = userAns == q.correctIndex
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, if (isRight) EmeraldGreen else CrimsonRed.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Q${idx + 1}. ${q.question}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = RoyalBlueDark
                    )
                    Text(
                        text = "Your answer: ${userAns?.let { q.options.getOrNull(it) } ?: "Not attempted"}",
                        fontSize = 12.sp,
                        color = if (isRight) EmeraldGreen else CrimsonRed,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (!isRight) {
                        Text(
                            text = "Correct answer: ${q.options[q.correctIndex]}",
                            fontSize = 12.sp,
                            color = EmeraldGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = q.explanation,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "%02d:%02d".format(mins, secs)
}
