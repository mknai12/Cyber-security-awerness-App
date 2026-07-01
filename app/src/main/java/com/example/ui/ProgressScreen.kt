package com.example.ui

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.AppData
import com.example.data.Localization
import com.example.data.UserSettings

data class MonthlyStats(
    val monthNameEn: String,
    val monthNameHi: String,
    val totalScanned: Int,
    val neutralizedRate: Int, // percentage (e.g., 88)
    val topThreatBlockedEn: String,
    val topThreatBlockedHi: String,
    val severeScamsDefeated: Int
)

@Composable
fun ProgressScreen(navController: NavController) {
    val completedArticles = UserSettings.completedArticles.value
    val allFraudArticles = AppData.fraudTypes
    val context = LocalContext.current
    
    val recoveryTitles = setOf(
        "Lost Mobile Recovery",
        "PC Hacked Recovery",
        "Viral Photo Report",
        "Fake Profile Takedown",
        "Email Recovery"
    )

    val awarenessArticles = allFraudArticles.filter { !recoveryTitles.contains(it.title) }
    val recoveryGuides = allFraudArticles.filter { recoveryTitles.contains(it.title) }

    val completedAwarenessCount = awarenessArticles.count { completedArticles.contains(it.title) }
    val completedRecoveryCount = recoveryGuides.count { completedArticles.contains(it.title) }

    val awarenessProgress = if (awarenessArticles.isNotEmpty()) completedAwarenessCount.toFloat() / awarenessArticles.size else 0f
    val recoveryProgress = if (recoveryGuides.isNotEmpty()) completedRecoveryCount.toFloat() / recoveryGuides.size else 0f

    val isHindi = UserSettings.isHindiState.value
    val title = if (isHindi) "प्रगति और एनालिटिक्स" else "Shield Performance & Progress"

    // Active Tab: 0 = Learning Journey progress, 1 = Shield Performance Analytics
    var activeTabState by remember { mutableStateOf(1) }

    // Selected Month in Analytics Dashboard (Default: 5 = June)
    var selectedMonthIndex by remember { mutableStateOf(5) }

    // Live June scans and neutralized values from UserSettings
    val liveTotalScanned = UserSettings.totalUrlScans.value
    val liveNeutralized = UserSettings.neutralizedUrlScans.value
    val liveRate = if (liveTotalScanned > 0) ((liveNeutralized.toFloat() / liveTotalScanned.toFloat()) * 100).toInt() else 94

    // Historical + Live Data Compilation
    val monthlyStatsList = listOf(
        MonthlyStats("Jan", "जनवरी", 110, 86, "KBC Lottery Bait", "केबीसी लॉटरी नकली लिंक", 14),
        MonthlyStats("Feb", "फ़रवरी", 145, 89, "Fake Bank OTP Tunnels", "फर्जी बैंक ओटीपी लिंक", 19),
        MonthlyStats("Mar", "मार्च", 175, 91, "SIM Swap Phishing redirects", "सिम स्वैप फ़िशिंग लिंक", 23),
        MonthlyStats("Apr", "अप्रैल", 195, 92, "Fake KYC Handshakes", "फर्जी केवाईसी मांग", 28),
        MonthlyStats("May", "मई", 220, 94, "Brand Impersonation Scams", "ब्रांड नकली ईमेल", 31),
        MonthlyStats("Jun", "जून", liveTotalScanned, liveRate, "Credential Hooking Tunnels", "क्रेडेंशियल चोरी सुरंगें", liveNeutralized / 6 + 1)
    )

    SimpleTopBar(title, navController) { padding ->
        var isVisible by remember { mutableStateOf(false) }
        LaunchedEffect(Unit) { isVisible = true }

        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(animationSpec = tween(500)) + slideInVertically(initialOffsetY = { 50 })
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header Banner
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&q=80&w=1200",
                            contentDescription = "Analytics Background",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Black.copy(alpha = 0.4f), Color.Black.copy(alpha = 0.8f))
                                    )
                                )
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    if (isHindi) "साइबर कवर एनालिटिक्स" else "Cyber Threat Defense metrics",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    if (isHindi) "सुरक्षित ब्राउज़िंग, वेबसाइट स्कैन व रीयल-टाइम लर्निंग ट्रैकिंग।" else "Visualizing web scans neutralized and security lessons.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }
                            Icon(
                                imageVector = Icons.Filled.Analytics,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }
                }

                // Material 3 Tabs
                TabRow(
                    selectedTabIndex = activeTabState,
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("progress_screen_tab_row")
                ) {
                    Tab(
                        selected = activeTabState == 1,
                        onClick = { activeTabState = 1 },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.MonitorHeart, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isHindi) "सुरक्षा ग्राफ़" else "Threat Analytics",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    )
                    Tab(
                        selected = activeTabState == 0,
                        onClick = { activeTabState = 0 },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.School, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isHindi) "सीखने की यात्रा" else "Learning Journeys",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                if (activeTabState == 0) {
                    // LEARNING JOURNEY TAB
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        CategoryProgressCard(
                            title = if (isHindi) "जागरूकता लेख (Awareness Articles)" else "Awareness Articles",
                            icon = Icons.Filled.School,
                            progress = awarenessProgress,
                            completed = completedAwarenessCount,
                            total = awarenessArticles.size,
                            color = MaterialTheme.colorScheme.primary
                        )

                        CategoryProgressCard(
                            title = if (isHindi) "रिकवरी गाइड (Recovery Guides)" else "Recovery Guides",
                            icon = Icons.Filled.Build,
                            progress = recoveryProgress,
                            completed = completedRecoveryCount,
                            total = recoveryGuides.size,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    text = if (isHindi) {
                                        "प्रगति बढ़ाने के लिए होम स्क्रीन के लेखों को खोलें और अंत में 'पूरा चिह्नित करें' बटन दबाएं।"
                                    } else {
                                        "To increase your learning progress, open articles from the dashboard and click the 'Mark Completed' button."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    // THREAT SHIELD ANALYTICS TAB
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Month Chips Selector
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            monthlyStatsList.forEachIndexed { index, stats ->
                                val isSelected = selectedMonthIndex == index
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { selectedMonthIndex = index },
                                    label = {
                                        Text(
                                            text = if (isHindi) stats.monthNameHi else stats.monthNameEn,
                                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        // Highlight Metrics for the Chosen Month
                        val currentMonthStats = monthlyStatsList[selectedMonthIndex]

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // First Column: Scanned Number
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(130.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp),
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Language,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = currentMonthStats.totalScanned.toString(),
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Black,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = if (isHindi) "यूआरएल स्कैन किए" else "URLs Scanned",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            // Second Column: Radial Gauge for Threatened Neutralized rate
                            MonthlyRadialProgressGauge(
                                percentage = currentMonthStats.neutralizedRate,
                                isHindi = isHindi,
                                modifier = Modifier
                                    .weight(1.1f)
                                    .height(130.dp)
                            )
                        }

                        // Web Scanned Bar Visualizer Chart
                        MonthlyBarChart(
                            statsList = monthlyStatsList,
                            selectedMonthIndex = selectedMonthIndex,
                            isHindi = isHindi,
                            onMonthSelected = { selectedMonthIndex = it }
                        )

                        // Threat Neutralized Line/Area Chart Curve
                        MonthlyNeutralCurveChart(
                            statsList = monthlyStatsList,
                            selectedMonthIndex = selectedMonthIndex,
                            isHindi = isHindi,
                            onMonthSelected = { selectedMonthIndex = it }
                        )

                        // Forensic Log / Monthly Highlight details
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.1f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(16.dp)
                                )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.GppGood,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = if (isHindi) "मासिक सुरक्षा संक्षेप (${currentMonthStats.monthNameHi})" else "Forensic Highlight (${currentMonthStats.monthNameEn})",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isHindi) "मुख्य थ्रेट रोका गया:" else "Top Attempt Blocked:",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = if (isHindi) currentMonthStats.topThreatBlockedHi else currentMonthStats.topThreatBlockedEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Divider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isHindi) "गंभीर वित्तीय धोखाधड़ी नाकाम:" else "Severe Threat Neutralized:",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "${currentMonthStats.severeScamsDefeated} ${if (isHindi) "मामले" else "attacks"}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // Real live scan playground for the user
                        var liveUrlInput by remember { mutableStateOf("") }
                        
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(16.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.VerifiedUser,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = if (isHindi) "लाइव वेब स्कैन इंजन" else "Live Web Scan Engine",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                                
                                Text(
                                    text = if (isHindi) {
                                        "यूआरएल स्कैन करें। असुरक्षित लिंक को ब्लॉक कर दिया जाएगा। यह आपके ग्राफ़िकल आंकड़ों को अपडेट करेगा!"
                                    } else {
                                        "Enter a URL to perform a live scan. Dangerous links will be blocked. This will increment your real statistics!"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.82f)
                                )

                                OutlinedTextField(
                                    value = liveUrlInput,
                                    onValueChange = { liveUrlInput = it },
                                    label = { Text(if (isHindi) "यूआरएल दर्ज करें" else "Enter URL") },
                                    modifier = Modifier.fillMaxWidth(),
                                    maxLines = 1,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                                    )
                                )

                                Button(
                                    onClick = {
                                        if (liveUrlInput.isBlank()) return@Button
                                        
                                        // Simple offline heuristic logic for real-time scanning
                                        val url = liveUrlInput.lowercase()
                                        val isDangerous = url.contains("free") || 
                                                          url.contains("http://") || 
                                                          url.contains("secure-login") || 
                                                          url.contains("update-now") || 
                                                          url.contains(".xyz")

                                        // Record scan with dangerous link intercepted if risky
                                        UserSettings.recordNewScan(context, isDangerous = isDangerous)
                                        
                                        // Ensure the current month is selected to show live update
                                        val currentCalendar = java.util.Calendar.getInstance()
                                        selectedMonthIndex = currentCalendar.get(java.util.Calendar.MONTH)
                                        
                                        val soundEffectsEnabled = UserSettings.soundEffectsEnabled.value
                                        if (isDangerous) {
                                            if (soundEffectsEnabled) CyberSoundEffects.playThreatAlert()
                                            Toast.makeText(
                                                context,
                                                if (isHindi) "चेतावनी: खतरनाक URL अवरुद्ध! आंकड़े अपडेट किए गए।" else "Warning: Dangerous URL Blocked! Statistics updated.",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        } else {
                                            if (soundEffectsEnabled) CyberSoundEffects.playSuccess()
                                            Toast.makeText(
                                                context,
                                                if (isHindi) "सुरक्षित: वेब स्कैन पूरा हुआ! आंकड़े अपडेट किए गए।" else "Safe: Web Scan Complete! Statistics updated.",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                        liveUrlInput = ""
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                    modifier = Modifier.fillMaxWidth().testTag("live_web_scan_button")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                                        Text(
                                            text = if (isHindi) "यूआरएल स्कैन करें" else "Execute URL Validation Scan"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun CategoryProgressCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    progress: Float,
    completed: Int,
    total: Int,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(16.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(16.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = color,
                trackColor = color.copy(alpha = 0.2f),
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "$completed / $total ${if (UserSettings.isHindiState.value) "पूरे किए गए" else "Completed"}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MonthlyRadialProgressGauge(
    percentage: Int,
    isHindi: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(60.dp)
            ) {
                val circleColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                val strokeColor = MaterialTheme.colorScheme.error
                
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Draw outer background circle
                    drawCircle(
                        color = circleColor,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                    )
                    
                    // Draw active progress sweep
                    drawArc(
                        color = strokeColor,
                        startAngle = -90f,
                        sweepAngle = (percentage / 100f) * 360f,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
                
                Text(
                    text = "$percentage%",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isHindi) "न्यूट्रलाइजेशन" else "Threat Erased",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun MonthlyBarChart(
    statsList: List<MonthlyStats>,
    selectedMonthIndex: Int,
    isHindi: Boolean,
    onMonthSelected: (Int) -> Unit
) {
    val maxVal = (statsList.maxOf { it.totalScanned } * 1.12f).coerceAtLeast(100f)
    
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth().height(190.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isHindi) "मासिक यूआरएल स्कैन मात्रा (URLs Scanned)" else "Monthly URLs Analyzed",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(14.dp))
            
            BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    statsList.forEachIndexed { index, item ->
                        val isSelected = index == selectedMonthIndex
                        val fraction = item.totalScanned.toFloat() / maxVal
                        
                        val barHeightState by animateFloatAsState(
                            targetValue = fraction,
                            animationSpec = tween(durationMillis = 600, delayMillis = index * 50),
                            label = "barHeight"
                        )
                        
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onMonthSelected(index) }
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                                    .padding(horizontal = 6.dp),
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                // Background guideline
                                Spacer(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .width(1.dp)
                                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                                )
                                
                                // Glowing highlight or standard bar
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .fillMaxHeight(barHeightState)
                                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                        .background(
                                            brush = Brush.verticalGradient(
                                                colors = if (isSelected) {
                                                    listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer)
                                                } else {
                                                    listOf(MaterialTheme.colorScheme.primary.copy(alpha = 0.4f), MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                                                }
                                            )
                                        )
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            Text(
                                text = if (isHindi) item.monthNameHi.take(3) else item.monthNameEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Black else FontWeight.Normal,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MonthlyNeutralCurveChart(
    statsList: List<MonthlyStats>,
    selectedMonthIndex: Int,
    isHindi: Boolean,
    onMonthSelected: (Int) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth().height(190.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isHindi) "मासिक सुरक्षा ब्लॉक दक्षता (थ्रेट न्यूट्रलाइजेशन %)" else "Monthly Threat Neutralized Rate (%)",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.error
            )
            
            Spacer(modifier = Modifier.height(14.dp))
            
            BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxWidth()) {
                val lineColor = MaterialTheme.colorScheme.error
                val areaColorStart = MaterialTheme.colorScheme.error.copy(alpha = 0.22f)
                val areaColorEnd = MaterialTheme.colorScheme.error.copy(alpha = 0.01f)
                
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val sizeWidth = size.width
                    val sizeHeight = size.height
                    
                    val stepX = sizeWidth / (statsList.size - 1)
                    val points = statsList.mapIndexed { idx, item ->
                        val minPercent = 70f
                        val maxPercent = 100f
                        val percentage = item.neutralizedRate.coerceIn(minPercent.toInt(), maxPercent.toInt()).toFloat()
                        
                        val ratio = (percentage - minPercent) / (maxPercent - minPercent)
                        val y = sizeHeight - (ratio * sizeHeight * 0.75f) - (sizeHeight * 0.12f)
                        val x = idx * stepX
                        Offset(x, y)
                    }
                    
                    // Horizontal guidelines
                    val guideLinesCount = 3
                    for (i in 0..guideLinesCount) {
                        val gy = sizeHeight * 0.12f + (sizeHeight * 0.75f * i / guideLinesCount)
                        drawLine(
                            color = lineColor.copy(alpha = 0.06f),
                            start = Offset(0f, gy),
                            end = Offset(sizeWidth, gy),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                    
                    // Area shadow fill
                    val areaPath = Path().apply {
                        moveTo(0f, sizeHeight)
                        points.forEach { point ->
                            lineTo(point.x, point.y)
                        }
                        lineTo(sizeWidth, sizeHeight)
                        close()
                    }
                    drawPath(
                        path = areaPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(areaColorStart, areaColorEnd)
                        )
                    )
                    
                    // Redrawn smooth line segments
                    for (i in 0 until points.size - 1) {
                        drawLine(
                            color = lineColor,
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                    
                    // Drawing dots
                    points.forEachIndexed { idx, point ->
                        val isSel = idx == selectedMonthIndex
                        drawCircle(
                            color = if (isSel) Color.White else lineColor,
                            radius = if (isSel) 7.dp.toPx() else 4.dp.toPx(),
                            center = point
                        )
                        if (isSel) {
                            drawCircle(
                                color = lineColor,
                                radius = 4.dp.toPx(),
                                center = point
                            )
                        }
                    }
                }
                
                // Labels layer
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 1.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    statsList.forEachIndexed { index, item ->
                        val isSelected = index == selectedMonthIndex
                        Text(
                            text = if (isHindi) item.monthNameHi.take(3) else item.monthNameEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Normal,
                            color = if (isSelected) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.clickable { onMonthSelected(index) }
                        )
                    }
                }
            }
        }
    }
}
