package com.example.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.Localization
import com.example.data.UserSettings

@Composable
fun SettingsScreen(navController: NavController) {
    val context = LocalContext.current
    var isDarkMode by remember { mutableStateOf(UserSettings.isDarkModeState.value) }
    var isHindiMode by remember { mutableStateOf(UserSettings.isHindiState.value) }
    var highResult by remember { mutableStateOf(UserSettings.highScore.value) }
    var soundEffectsEnabled by remember { mutableStateOf(UserSettings.soundEffectsEnabled.value) }

    // Sync variables if preference updates
    LaunchedEffect(UserSettings.isDarkModeState.value) {
        isDarkMode = UserSettings.isDarkModeState.value
    }
    LaunchedEffect(UserSettings.isHindiState.value) {
        isHindiMode = UserSettings.isHindiState.value
    }
    LaunchedEffect(UserSettings.soundEffectsEnabled.value) {
        soundEffectsEnabled = UserSettings.soundEffectsEnabled.value
    }

    SimpleTopBar(Localization.get("Advanced Settings"), navController) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // General Theme Option
            item {
                Text(
                    text = Localization.get("Aesthetic Styling"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isDarkMode) Localization.get("Dark Cyber-Defense Mode") else Localization.get("Light Security Mode"),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isDarkMode) Localization.get("Optimized for visual energy defense and alert readability.") else Localization.get("Clean sterile day scheme for outdoor readability."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            Switch(
                                checked = isDarkMode,
                                onCheckedChange = { checked ->
                                    isDarkMode = checked
                                    UserSettings.setDarkMode(context, checked)
                                    CyberSoundEffects.playClick()
                                }
                            )
                        }
                    }
                }
            }

            // Language Support Option
            item {
                Text(
                    text = Localization.get("Language & Localization"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = Localization.get("Multilingual Support"),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isHindiMode) Localization.get("Current Display: Hindi (हिंदी)") else Localization.get("Current Display: English (en)"),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            Button(
                                onClick = {
                                    val nextMode = !isHindiMode
                                    isHindiMode = nextMode
                                    UserSettings.setHindiMode(context, nextMode)
                                    CyberSoundEffects.playClick()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            ) {
                                Text(if (isHindiMode) Localization.get("Switch English") else Localization.get("Switch Hindi"))
                             }
                        }
                    }
                }
            }

            // Audio Feedback Option
            item {
                Text(
                    text = if (isHindiMode) "ऑडियो फ़ीडबैक सेटिंग्स" else "Audio Feedback Settings",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isHindiMode) "अलर्ट और नेविगेशन ध्वनियाँ" else "Alert & Navigation Sounds",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isHindiMode) "सक्सेस चाइम, थ्रेट टोन और वास्तविक समय के ऑडियो प्रभाव" else "Real-time synthesized status chimes, scan sweeps, and warning siren feedback.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            Switch(
                                checked = soundEffectsEnabled,
                                onCheckedChange = { checked ->
                                    soundEffectsEnabled = checked
                                    UserSettings.setSoundEffectsEnabled(context, checked)
                                    if (checked) {
                                        CyberSoundEffects.playSuccess()
                                    }
                                }
                            )
                        }
                    }
                }
            }

            // Gemini API Configuration
            item {
                Text(
                    text = if (isHindiMode) "Gemini एआई कॉन्फ़िगरेशन" else "Gemini AI Configuration",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (isHindiMode) "अपनी Gemini API Key जोड़ें" else "Set Your Gemini API Key",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindiMode) 
                                "लाइव एआई मॉडल प्रतिक्रियाओं को सक्षम करने के लिए अपनी निजी सुरक्षा कुंजी दर्ज करें। यह कुंजी डिवाइस पर स्थानीय रूप से सहेजी जाती है।" 
                                else "Enter your personal Gemini API key to enable live generative assistant capacities. Key is saved local-only inside private storage.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        var apiKeyInput by remember { mutableStateOf(UserSettings.customApiKey.value) }
                        
                        OutlinedTextField(
                            value = apiKeyInput,
                            onValueChange = { 
                                apiKeyInput = it
                                UserSettings.saveCustomApiKey(context, it)
                            },
                            placeholder = { Text("AIzaSy...") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            label = { Text("Gemini API Key") },
                            trailingIcon = {
                                if (apiKeyInput.isNotEmpty()) {
                                    IconButton(onClick = { 
                                        apiKeyInput = ""
                                        UserSettings.saveCustomApiKey(context, "")
                                    }) {
                                        Icon(Icons.Filled.Clear, contentDescription = "Clear API Key")
                                    }
                                }
                            }
                        )
                    }
                }
            }

            // User Analytics & High Score Tracker
            item {
                Text(
                    text = Localization.get("User Training Statistics"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = Color(0xFFFFD166), modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = Localization.get("Quiz Champion Score"),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${Localization.get("Your record high: ")}$highResult${Localization.get(" pts")}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }

            // Reset Statistics Options
            item {
                Text(
                    text = Localization.get("Application Control"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) {
                    ListItem(
                        headlineContent = { Text(Localization.get("Reset Progress Data"), fontWeight = FontWeight.Bold) },
                        supportingContent = { Text(Localization.get("Wipes recorded quiz scores and safety progression flags.")) },
                        trailingContent = {
                            IconButton(onClick = {
                                UserSettings.saveHighScore(context, 0)
                                highResult = 0
                                CyberSoundEffects.playThreatAlert()
                            }) {
                                Icon(Icons.Filled.DeleteSweep, contentDescription = "Wipe progress", tint = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                    )
                }
            }
        }
    }
}
