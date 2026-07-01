package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.AssessmentResult
import com.example.data.GeminiService
import com.example.data.Localization
import com.example.data.UserSettings
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed class AssessorState {
    object Idle : AssessorState()
    object Loading : AssessorState()
    data class Success(val result: AssessmentResult) : AssessorState()
    data class Error(val message: String) : AssessorState()
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiAssessorScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isHindi = UserSettings.isHindiState.value

    var selectedTab by remember { mutableStateOf("URL") } // "URL" or "EMAIL"
    var inputValue by remember { mutableStateOf("") }
    var assessorState by remember { mutableStateOf<AssessorState>(AssessorState.Idle) }

    // Dynamic scanner ticker phrases while AI is analyzing
    val scannerPhrases = if (isHindi) {
        listOf(
            "डोमेन संरचना और सुरक्षा प्रमाणन की जांच कर रहा है...",
            "संदेहास्पद शब्दों और तात्कालिकता के संकेतों की तलाश कर रहा है...",
            "संभावित फ़िशिंग और स्पूफ़िंग पैटर्न की तुलना कर रहा है...",
            "एआई एल्गोरिदम हीुरिस्टिक्स निष्पादित की जा रही है...",
            "आपके हित के सुरक्षित कदम निर्धारित किए जा रहे हैं..."
        )
    } else {
        listOf(
            "Verifying security certificates & domain patterns...",
            "Scanning for high-stress urgency cues & spam words...",
            "Comparing against lookalike credential theft tactics...",
            "Executing advanced AI heuristic algorithms...",
            "Formulating custom safety instructions specifically for you..."
        )
    }

    var tickerIndex by remember { mutableStateOf(0) }

    // Coroutine to animate ticker phrases when loading
    LaunchedEffect(assessorState) {
        if (assessorState is AssessorState.Loading) {
            tickerIndex = 0
            while (assessorState is AssessorState.Loading) {
                delay(3000)
                tickerIndex = (tickerIndex + 1) % scannerPhrases.size
            }
        }
    }

    val screenTitle = if (isHindi) "एआई धोखाधड़ी विश्लेषक" else "AI Fraud Analyzer"

    SimpleTopBar(screenTitle, navController) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dynamic Header Graphic
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=1200&q=80", // Cyber shield abstract data globe
                    contentDescription = "AI Scanner Header Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
                            )
                        )
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Column {
                        Text(
                            text = if (isHindi) "एआई-पावर्ड सुरक्षा ऑडिट" else "AI-Powered Security Audit",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isHindi) "संदिग्ध लिंक या ईमेल का तुरंत विश्लेषण करें।" else "Analyze suspect links or email subjects instantly.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Selector Tabs (URL vs Email)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val urlTabSelected = selectedTab == "URL"
                    val emailTabSelected = selectedTab == "EMAIL"

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (urlTabSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
                            .clickable {
                                selectedTab = "URL"
                                inputValue = ""
                                assessorState = AssessorState.Idle
                            }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Link,
                                contentDescription = null,
                                tint = if (urlTabSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "वेबसाइट लिंक" else "Website URL",
                                fontWeight = FontWeight.Bold,
                                color = if (urlTabSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (emailTabSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
                            .clickable {
                                selectedTab = "EMAIL"
                                inputValue = ""
                                assessorState = AssessorState.Idle
                            }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Mail,
                                contentDescription = null,
                                tint = if (emailTabSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "ईमेल विषय" else "Email Subject",
                                fontWeight = FontWeight.Bold,
                                color = if (emailTabSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Input card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = if (selectedTab == "URL") {
                                if (isHindi) "संदिग्ध वेबसाइट यूआरएल (URL) दर्ज करें" else "Enter Suspicious Website URL"
                            } else {
                                if (isHindi) "संदिग्ध ईमेल का विषय दर्ज करें" else "Enter Suspicious Email Subject"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        OutlinedTextField(
                            value = inputValue,
                            onValueChange = { inputValue = it },
                            placeholder = {
                                Text(
                                    if (selectedTab == "URL") "e.g., http://sbi-card-verify.net"
                                    else "e.g., URGENT: Complete your verification reward inside!"
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(12.dp),
                            leadingIcon = {
                                Icon(
                                    if (selectedTab == "URL") Icons.Filled.Language else Icons.Filled.Subject,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                            )
                        )

                        // Sample test chips
                        Text(
                            text = if (isHindi) "उदाहरण आजमाएं:" else "Try examples:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val example1 = if (selectedTab == "URL") "http://free-lottery-kbc-rewards.com" else "URGENT: Click here to claim your \$50,000 lottery cash prize!"
                            val example2 = if (selectedTab == "URL") "https://security-update-netflix.org" else "Notice: Your KYC account has been blocked. Verify instantly!"

                            AssistChip(
                                onClick = { inputValue = example1 },
                                label = { Text(if (selectedTab == "URL") "KBC Lottery URL" else "Cash Win Bait") },
                                colors = AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            )
                            AssistChip(
                                onClick = { inputValue = example2 },
                                label = { Text(if (selectedTab == "URL") "Fake Netflix Link" else "Account Block Alarm") },
                                colors = AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            )
                        }

                        Spacer(Modifier.height(4.dp))

                        val analyzeLabel = if (isHindi) "एआई विश्लेषण शुरू करें" else "Trigger AI Analysis"
                        Button(
                            onClick = {
                                if (inputValue.isNotBlank()) {
                                    scope.launch {
                                        assessorState = AssessorState.Loading
                                        try {
                                            val apiType = if (selectedTab == "URL") "URL" else "EMAIL_SUBJECT"
                                            val result = GeminiService.assessRisk(inputValue, apiType, isHindi)
                                            assessorState = AssessorState.Success(result)
                                            if (apiType == "URL") {
                                                com.example.data.UserSettings.recordNewScan(context, result.riskLevel != "LOW")
                                            }
                                        } catch (e: IllegalStateException) {
                                            assessorState = AssessorState.Error("API_NOT_CONFIGURED")
                                        } catch (e: Exception) {
                                            assessorState = AssessorState.Error(e.message ?: "Unknown Error occurred")
                                        }
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            enabled = inputValue.isNotBlank() && assessorState !is AssessorState.Loading,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(analyzeLabel, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Dynamic UI States
                AnimatedContent(
                    targetState = assessorState,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                    },
                    label = "assessor_state"
                ) { state ->
                    when (state) {
                        is AssessorState.Idle -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Security,
                                        contentDescription = null,
                                        modifier = Modifier.size(64.dp),
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                                    )
                                    Text(
                                        text = if (isHindi) "एआई विश्लेषण रिपोर्ट के लिए सबमिट करें।" else "Provide input and secure your actions with AI.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                        is AssessorState.Loading -> {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = MaterialTheme.colorScheme.primary,
                                        strokeWidth = 4.dp,
                                        modifier = Modifier.size(48.dp)
                                    )
                                    
                                    // Animated text phrases during background process
                                    AnimatedContent(
                                        targetState = tickerIndex,
                                        transitionSpec = {
                                            slideInVertically { h -> -h } + fadeIn() togetherWith
                                                    slideOutVertically { h -> h } + fadeOut()
                                        },
                                        label = "ticker"
                                    ) { idx ->
                                        Text(
                                            text = scannerPhrases[idx],
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }
                        is AssessorState.Success -> {
                            AssessmentReportCard(result = state.result, isHindi = isHindi)
                        }
                        is AssessorState.Error -> {
                            if (state.message == "API_NOT_CONFIGURED") {
                                ApiKeyWarningCard(isHindi)
                            } else {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Icon(
                                            Icons.Filled.Error,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                        Column {
                                            Text(
                                                text = if (isHindi) "विश्लेषण विफल रहा" else "Assessment Failed",
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onErrorContainer
                                            )
                                            Text(
                                                text = state.message,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Compliance Warnings (Secure BuildConfig warnings)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isHindi) "गोपनीयता और डेटा सुरक्षा" else "Privacy & Data Protection",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = if (isHindi) {
                                "एआई मॉडल इनपुट का विश्लेषण करके संदिग्ध पैटर्न निकालता है। अपनी व्यक्तिगत गोपनीय जानकारी (जैसे पासवर्ड, पिन, या कार्ड नंबर) दर्ज न करें।"
                            } else {
                                "Our core AI models decode patterns inside parameters. Do not enter extremely personal information like cleartext PINs, live passwords, or financial cards."
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ApiKeyWarningCard(isHindi: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp),
        border = borderStroke(1.dp, MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Key,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(36.dp)
                )
                Text(
                    text = if (isHindi) "जेमिनी एपीआई कुंजी अनुपलब्ध" else "Gemini API Key Missing",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Text(
                text = if (isHindi) {
                    "एआई विश्लेषण का उपयोग करने के लिए, आपको अपनी जेमिनी एपीआई कुंजी (Gemini API Key) सेट करनी होगी:\n\n" +
                            "1. Google AI Studio के 'Secrets panel' पर जाएं।\n" +
                            "2. वहां 'GEMINI_API_KEY' नामक एक सीक्रेट की बनाएं।\n" +
                            "3. अपनी जेमिनी एपीआई की को वहां दर्ज करें। ऐप इसे स्वचालित रूप से पढ़ लेगा!"
                } else {
                    "To access our advanced AI risk scanning features, you need to configure your Gemini API Key:\n\n" +
                            "1. Unlock the 'Secrets panel' inside Google AI Studio.\n" +
                            "2. Define a secret key named 'GEMINI_API_KEY'.\n" +
                            "3. Insert your Gemini api key. Build systems will sync and authorize instantly!"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f))

            Text(
                text = "Security Warning: I have included your API keys in the generated APK file for this prototype. Please be aware that Android APKs can be easily decompiled, and these keys can be extracted by anyone who has access to the file. Do not share this APK file publicly or with unauthorized individuals to prevent potential misuse.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssessmentReportCard(result: AssessmentResult, isHindi: Boolean) {
    // Determine card theme matching risk level
    val riskTheme = when (result.riskLevel) {
        "LOW" -> RiskTheme(
            color = Color(0xFF06D6A0),
            backgroundColor = Color(0xFFE6FDFC),
            label = if (isHindi) "कम जोखिम (LOW)" else "LOW RISK",
            icon = Icons.Filled.GppGood
        )
        "MEDIUM" -> RiskTheme(
            color = Color(0xFFFFD166),
            backgroundColor = Color(0xFFFFFBEB),
            label = if (isHindi) "मध्यम जोखिम (MEDIUM)" else "MEDIUM RISK",
            icon = Icons.Filled.ReportProblem
        )
        "HIGH" -> RiskTheme(
            color = Color(0xFFF4A261),
            backgroundColor = Color(0xFFFEF2E6),
            label = if (isHindi) "उच्च जोखिम (HIGH)" else "HIGH RISK",
            icon = Icons.Filled.Warning
        )
        else -> RiskTheme(
            color = Color(0xFFE63946),
            backgroundColor = Color(0xFFFDF2F2),
            label = if (isHindi) "गंभीर जोखिम (CRITICAL)" else "CRITICAL RISK",
            icon = Icons.Filled.Dangerous
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header: Category and badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) "विश्लेषण निष्कर्ष" else "Audit Findings",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Text(
                        text = result.category,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Surface(
                    color = riskTheme.color.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.border(1.dp, riskTheme.color.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(riskTheme.icon, contentDescription = null, tint = riskTheme.color, modifier = Modifier.size(16.dp))
                        Text(
                            text = riskTheme.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = riskTheme.color
                        )
                    }
                }
            }

            // Realtime Lottie-style vector feedback animation representing Safe/Dangerous status
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                LottieSubtleAnimation(riskLevel = result.riskLevel)
            }

            HorizontalDivider()

            // Heuristic Gauge & Risk Score Progress meter
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(riskTheme.color.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { result.score.toFloat() / 100f },
                        modifier = Modifier.fillMaxSize(),
                        color = riskTheme.color,
                        strokeWidth = 6.dp,
                        trackColor = riskTheme.color.copy(alpha = 0.2f),
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${result.score}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = riskTheme.color
                        )
                        Text(
                            text = if (isHindi) "जोखिम" else "Risk",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) "विश्वास रेटिंग हीुरिस्टिक्स" else "Confidence Safety Gauge",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isHindi) {
                            "एआई ने तत्वों के जोखिम स्तर को ${result.score}/100 पर प्रमाणित किया है।"
                        } else {
                            "AI calculations identified safety metrics resulting in a ${result.score}% probability of danger."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }

            // Explanation Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (isHindi) "विश्लेषण विवरण" else "Analysis Breakdown",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = result.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Patterns Tags Row
            if (result.patterns.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isHindi) "पहचाने गए खतरे के संकेत" else "Identified Risk Patterns",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        result.patterns.forEach { pattern ->
                            SuggestionChip(
                                onClick = { },
                                label = { Text(pattern, style = MaterialTheme.typography.labelSmall) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = riskTheme.color.copy(alpha = 0.05f),
                                    labelColor = riskTheme.color
                                ),
                                border = borderStroke(1.dp, riskTheme.color.copy(alpha = 0.3f))
                            )
                        }
                    }
                }
            }

            // Recommended Action Procedures
            if (result.actions.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isHindi) "सुरक्षा निर्देश (कदम-दर-कदम)" else "Recommended Action Procedures",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    result.actions.forEachIndexed { index, action ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(vertical = 2.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (index + 1).toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(
                                text = action,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

data class RiskTheme(
    val color: Color,
    val backgroundColor: Color,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

// Helper of border Stroke definition
fun borderStroke(width: androidx.compose.ui.unit.Dp, color: Color) =
    androidx.compose.foundation.BorderStroke(width, color)
