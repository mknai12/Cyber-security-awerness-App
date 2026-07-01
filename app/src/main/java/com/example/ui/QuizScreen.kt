package com.example.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.platform.LocalContext
import com.example.data.AppData
import com.example.data.Localization
import com.example.data.UserSettings

@Composable
fun QuizScreen(navController: NavController) {
    val context = LocalContext.current
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResult by remember { mutableStateOf(false) }

    SimpleTopBar(Localization.get("Cyber Security Quiz"), navController) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
            if (showResult) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Filled.WorkspacePremium,
                        contentDescription = null,
                        tint = Color(0xFFFFD166),
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(Modifier.height(24.dp))
                    Text(
                        text = Localization.get("Training Complete!"),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "${Localization.get("Your Total Score: ")} $score / ${AppData.quizQuestions.size}",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = {
                            currentQuestionIndex = 0
                            score = 0
                            showResult = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(Localization.get("Play Again"))
                    }
                }
            } else {
                val questionOriginal = AppData.quizQuestions[currentQuestionIndex]
                val question = Localization.translateQuizQuestion(questionOriginal)
                
                Text(
                    text = "${Localization.get("Question ")} ${currentQuestionIndex + 1} ${Localization.get(" of ")} ${AppData.quizQuestions.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(32.dp))
                
                question.options.forEachIndexed { index, option ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                val isCorrect = index == question.correctAnswerIndex
                                val gainedScore = if (isCorrect) score + 1 else score
                                if (isCorrect) {
                                    score++
                                    CyberSoundEffects.playSuccess()
                                } else {
                                    CyberSoundEffects.playThreatAlert()
                                }
                                if (currentQuestionIndex < AppData.quizQuestions.size - 1) {
                                    currentQuestionIndex++
                                } else {
                                    showResult = true
                                    UserSettings.saveHighScore(context, gainedScore)
                                }
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = option,
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
