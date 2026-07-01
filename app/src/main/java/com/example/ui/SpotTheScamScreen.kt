package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.data.AppData
import com.example.data.ScamClue
import com.example.data.ScamTemplate
import com.example.data.UserSettings
import com.example.data.Localization

@Composable
fun SpotTheScamScreen(navController: NavController) {
    var templates by remember { mutableStateOf(AppData.scamTemplates) }
    var currentIndex by remember { mutableStateOf(0) }
    
    val currentTemplateOriginal = templates[currentIndex]
    val currentTemplate = Localization.translateScamTemplate(currentTemplateOriginal)
    
    // Set of phrases that the user has successfully highlighted/tapped
    val foundClues = remember { mutableStateMapOf<String, Boolean>() }
    
    // When switching templates, clear the found clues
    LaunchedEffect(currentIndex) {
        foundClues.clear()
    }
    
    // Shows popup dialog explanation of the clicked clue
    var activeExplanation by remember { mutableStateOf<ScamClue?>(null) }
    
    // Decided action: "none", "trusted" (trusted/processed), "blocked" (reported/blocked)
    var userDecision by remember { mutableStateOf("") }
    var gameCompleted by remember { mutableStateOf(false) }
    var totalScore by remember { mutableIntStateOf(0) }

    SimpleTopBar(Localization.get("Spot the Scam!"), navController) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                
                // Header instruction banner
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                Localization.get("Security Training: Spot the Scam"),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            Localization.get("Instructions: Tap on any suspicious phrases inside the message body. They will light up and explain the scammer's trick. After review, use the action buttons at the bottom to make your final choice!"),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            // Level indicator
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${Localization.get("Challenge ")}${currentIndex + 1}${Localization.get(" of ")}${templates.size}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    
                    Text(
                        "${Localization.get("Score: ")}$totalScore${Localization.get(" pts")}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / templates.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }

            // Interactive Mock Frame representing SMS or Email
            item {
                if (currentTemplate.isSms) {
                    SmsMockFrame(
                        template = currentTemplate,
                        foundClues = foundClues,
                        onClueClicked = { clue ->
                            foundClues[clue.phrase] = true
                            activeExplanation = clue
                        }
                    )
                } else {
                    EmailMockFrame(
                        template = currentTemplate,
                        foundClues = foundClues,
                        onClueClicked = { clue ->
                            foundClues[clue.phrase] = true
                            activeExplanation = clue
                        }
                    )
                }
            }

            // Progress in clues discovered
            item {
                if (currentTemplate.isScam) {
                    val remainingCount = currentTemplate.clues.size - foundClues.keys.size
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Suspicious flags identified: ${foundClues.keys.size} / ${currentTemplate.clues.size}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (remainingCount == 0) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Verified, contentDescription = null, tint = Color(0xFF06D6A0))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("All Spotted!", color = Color(0xFF06D6A0), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                                }
                            } else {
                                Text(
                                    text = "$remainingCount left",
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                } else {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.GppGood, contentDescription = null, tint = Color(0xFF06D6A0))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = com.example.data.Localization.get("This seems to be an authentic message from Google."),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Action Selection: Trust / Process or Report / Block
            item {
                if (userDecision.isEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            com.example.data.Localization.get("What is your final verdict?"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Button(
                                onClick = {
                                    userDecision = "trusted"
                                    if (!currentTemplate.isScam) {
                                        totalScore += 25 // Right choice for legit message
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF06D6A0), contentColor = Color.Black),
                                modifier = Modifier.weight(1f).height(50.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.Done, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(com.example.data.Localization.get("Trust & Process"), fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = {
                                    userDecision = "blocked"
                                    if (currentTemplate.isScam) {
                                        totalScore += 25
                                        // Bonus points for spotting all clues
                                        if (foundClues.size == currentTemplate.clues.size) {
                                            totalScore += 15
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                modifier = Modifier.weight(1f).height(50.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.Block, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(com.example.data.Localization.get("Report & Block"), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                } else {
                    // Reveal feedback
                    VerdictFeedbackCard(
                        template = currentTemplate,
                        isCorrect = (userDecision == "blocked" && currentTemplate.isScam) || (userDecision == "trusted" && !currentTemplate.isScam),
                        onNext = {
                            if (currentIndex < templates.size - 1) {
                                currentIndex++
                                userDecision = ""
                            } else {
                                gameCompleted = true
                            }
                        }
                    )
                }
            }
            
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }

    // Interactive Clue Explanation Popup
    activeExplanation?.let { clue ->
        AlertDialog(
            onDismissRequest = { activeExplanation = null },
            icon = { Icon(Icons.Filled.Info, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(40.dp)) },
            title = {
                Text(
                    text = com.example.data.Localization.get("Scam Indicator Spotted!"),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "\"${clue.phrase}\"",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = clue.explanation,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { activeExplanation = null }
                ) {
                    Text(com.example.data.Localization.get("Got it"), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        )
    }

    // Game completed summary
    if (gameCompleted) {
        AlertDialog(
            onDismissRequest = { /* Force action explicitly */ },
            icon = { Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = Color(0xFFFFD166), modifier = Modifier.size(64.dp)) },
            title = {
                Text(
                    text = com.example.data.Localization.get("Training Complete!"),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${com.example.data.Localization.get("Your Total Score: ")}$totalScore${com.example.data.Localization.get(" pts")}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = com.example.data.Localization.get("Fantastic job improving your security shield! You are now better prepared against online fraud. Continue sharing these guidelines with friends and family to stay safe."),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(com.example.data.Localization.get("Return to Dashboard"), fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
fun SmsMockFrame(
    template: ScamTemplate,
    foundClues: Map<String, Boolean>,
    onClueClicked: (ScamClue) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceStateGroupColor),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
    ) {
        Column {
            // Simulated Phone Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(vertical = 12.dp, horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Sms, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = template.sender,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "SMS • ${template.recipient}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                }
            }

            // Message Bubble Area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Start)
                        .clip(RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomEnd = 16.dp, bottomStart = 16.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f), RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomEnd = 16.dp, bottomStart = 16.dp))
                        .padding(14.dp)
                ) {
                    InteractiveBodyText(
                        body = template.body,
                        clues = template.clues,
                        foundClues = foundClues,
                        onClueClicked = onClueClicked
                    )
                }
            }
        }
    }
}

@Composable
fun EmailMockFrame(
    template: ScamTemplate,
    foundClues: Map<String, Boolean>,
    onClueClicked: (ScamClue) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
    ) {
        Column {
            // Simulated Email Client Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Email, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Inbox",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "From: ",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                    Text(
                        text = template.sender,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "To: ",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "me (user@workmail.com)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Subject: ${template.subject}",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))

            // Email body content portion
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(16.dp)
            ) {
                InteractiveBodyText(
                    body = template.body,
                    clues = template.clues,
                    foundClues = foundClues,
                    onClueClicked = onClueClicked
                )
            }
        }
    }
}

@Composable
fun InteractiveBodyText(
    body: String,
    clues: List<ScamClue>,
    foundClues: Map<String, Boolean>,
    onClueClicked: (ScamClue) -> Unit
) {
    val highlightColor = MaterialTheme.colorScheme.error
    val lightHighlight = MaterialTheme.colorScheme.errorContainer
    val onLightHighlight = MaterialTheme.colorScheme.onErrorContainer
    val textColor = MaterialTheme.colorScheme.onSurface

    // Custom build annotated string to slice/match substrings
    val annotatedString = buildAnnotatedString {
        var currentIndex = 0
        val sortedClues = clues.sortedBy { body.indexOf(it.phrase) }

        for (clue in sortedClues) {
            val startIndex = body.indexOf(clue.phrase, currentIndex)
            if (startIndex == -1) continue

            // Append the preceding non-clue text
            if (startIndex > currentIndex) {
                withStyle(style = SpanStyle(color = textColor)) {
                    append(body.substring(currentIndex, startIndex))
                }
            }

            // Append clickable styled clue text
            val isFound = foundClues[clue.phrase] == true
            pushStringAnnotation(tag = "ScamCluePhrase", annotation = clue.phrase)
            
            withStyle(
                style = SpanStyle(
                    color = if (isFound) onLightHighlight else textColor,
                    background = if (isFound) lightHighlight else Color.Transparent,
                    fontWeight = if (isFound) FontWeight.Bold else FontWeight.Normal,
                    fontStyle = if (isFound) FontStyle.Normal else FontStyle.Italic,
                    textDecoration = if (isFound) androidx.compose.ui.text.style.TextDecoration.Underline else androidx.compose.ui.text.style.TextDecoration.None
                )
            ) {
                append(clue.phrase)
            }
            
            pop()

            currentIndex = startIndex + clue.phrase.length
        }

        // Append any trailing text
        if (currentIndex < body.length) {
            withStyle(style = SpanStyle(color = textColor)) {
                append(body.substring(currentIndex))
            }
        }
    }

    ClickableText(
        text = annotatedString,
        style = LocalTextStyle.current.copy(lineHeight = 22.sp, fontSize = 15.sp),
        onClick = { offset ->
            annotatedString.getStringAnnotations(tag = "ScamCluePhrase", start = offset, end = offset)
                .firstOrNull()?.let { annotation ->
                    clues.find { it.phrase == annotation.item }?.let { clue ->
                        onClueClicked(clue)
                    }
                }
        }
    )
}

@Composable
fun VerdictFeedbackCard(
    template: ScamTemplate,
    isCorrect: Boolean,
    onNext: () -> Unit
) {
    val isDarkMode = com.example.data.UserSettings.isDarkModeState.value
    val cardBg = if (isDarkMode) {
        if (isCorrect) Color(0x1F00E676) else Color(0x1FFF5252)
    } else {
        if (isCorrect) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
    }
    val mainColor = if (isDarkMode) {
        if (isCorrect) Color(0xFF00E676) else Color(0xFFFF5252)
    } else {
        if (isCorrect) Color(0xFF2E7D32) else Color(0xFFC62828)
    }
    val contentTextColor = MaterialTheme.colorScheme.onSurface
    val detailTextColor = MaterialTheme.colorScheme.onSurfaceVariant

    Card(
        colors = CardDefaults.cardColors(
            containerColor = cardBg
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 2.dp,
                color = mainColor,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                    contentDescription = null,
                    tint = mainColor,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (isCorrect) "Excellent Decision!" else "Security Threat Detected!",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = mainColor
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = if (template.isScam) {
                    if (isCorrect) {
                        "Correct! You wisely identified this as a cyber scam and blocked it. By blocking, you successfully secure your personal accounts from data theft."
                    } else {
                        "Oh no! This was indeed a malicious cyber scam. Trusting or clicking this message exposes you to credential harvesting, local hack links, or financial theft."
                    }
                } else {
                    if (isCorrect) {
                        "Correct! This is physically a legitimate security update. Understanding which transactions or alerts are clean prevents false alarms."
                    } else {
                        "Warning! This was a clean and authentic security alert from Google. While staying alert is good, blocking verified company security messages might leave you unaware of authentic hacker logins."
                    }
                },
                style = MaterialTheme.typography.bodyLarge,
                color = contentTextColor
            )

            if (template.isScam) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Key indicators to always notice:",
                    fontWeight = FontWeight.Bold,
                    color = contentTextColor,
                    style = MaterialTheme.typography.bodyMedium
                )
                template.clues.forEach { clue ->
                    Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.Top) {
                        Text("• ", fontWeight = FontWeight.Bold, color = contentTextColor)
                        Text(
                            text = "${clue.phrase}: ${clue.explanation}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = detailTextColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onNext,
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = mainColor
                )
            ) {
                Text("Continue", fontWeight = FontWeight.Bold, color = if (isDarkMode) Color.Black else Color.White)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = if (isDarkMode) Color.Black else Color.White)
            }
        }
    }
}

// Help extend ColorScheme details safely
private val ColorScheme.surfaceStateGroupColor: Color
    @Composable
    get() = if (UserSettings.isDarkModeState.value) Color(0xFF141F2E) else Color(0xFFF1F3F5)
