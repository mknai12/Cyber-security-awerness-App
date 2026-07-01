package com.example.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.example.data.AppData
import com.example.data.Localization
import com.example.data.Article

@Composable
fun WhatIsFraudScreen(navController: NavController) {
    val context = LocalContext.current
    val translatedTitle = Localization.get("What is Cyber Fraud?")
    val definitionText = Localization.getWhatIsCyberFraud()
    val howWorkText = Localization.getHowCriminalsWork()

    SimpleTopBar(
        title = translatedTitle,
        navController = navController,
        actions = {
            IconButton(onClick = {
                val shareBody = """
                    🛡️ *Cyber Security Guide: $translatedTitle* 🛡️
                    
                    $definitionText
                    
                    *How Criminals Work:*
                    $howWorkText
                    
                    👉 *Stay alert and secure!* Shared via Cyber Fraud Awareness App.
                """.trimIndent()
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, translatedTitle)
                    putExtra(Intent.EXTRA_TEXT, shareBody)
                }
                context.startActivity(Intent.createChooser(intent, "Share Guide Via"))
            }) {
                Icon(Icons.Filled.Share, contentDescription = "Share Guide", tint = MaterialTheme.colorScheme.primary)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.Security,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = Localization.get("Stay Alert, Stay Secure"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
            item {
                Text(
                    text = Localization.get("Definition"),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(definitionText, color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.bodyLarge, lineHeight = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp))
                Spacer(modifier = Modifier.height(32.dp))
            }
            item {                
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.BugReport,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(80.dp)
                        )
                    }
                }
            }
            item {
                Text(
                    text = Localization.get("How Criminals Work"),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(howWorkText, color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.bodyLarge, lineHeight = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp))
            }
        }
    }
}

@Composable
fun FraudTypesScreen(navController: NavController) {
    SimpleTopBar(Localization.get("Types of Cyber Fraud"), navController) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Spacer(Modifier.height(8.dp)) }
            itemsIndexed(AppData.fraudTypes) { index, fraudOriginal ->
                val fraud = Localization.translateArticle(fraudOriginal)
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { navController.navigate("fraud_detail/$index") },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                        Spacer(Modifier.width(16.dp))
                        Text(fraud.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun FraudDetailScreen(navController: NavController, index: Int) {
    val fraudOriginal = AppData.fraudTypes.getOrNull(index)
    if (fraudOriginal == null) {
        navController.popBackStack()
        return
    }

    val fraud = Localization.translateArticle(fraudOriginal)
    val context = LocalContext.current

    SimpleTopBar(
        title = fraud.title,
        navController = navController,
        actions = {
            IconButton(onClick = { shareArticle(context, fraud) }) {
                Icon(Icons.Filled.Share, contentDescription = "Share Warning", tint = MaterialTheme.colorScheme.primary)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Text(Localization.get("Definition"), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(fraud.description, color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(24.dp))
            }

            if (fraud.example != null) {
                item {
                    Text(Localization.get("Example"), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(fraud.example, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }

            if (fraud.prevention.isNotEmpty()) {
                item {
                    Text(Localization.get("Prevention Tips"), style = MaterialTheme.typography.titleLarge, color = Color(0xFF06D6A0), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    fraud.prevention.forEach { tip ->
                        Row(modifier = Modifier.padding(vertical = 4.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF06D6A0), modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(tip, color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }

            if (fraud.warning != null) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(16.dp)) {
                            Icon(Icons.Filled.Error, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                            Spacer(Modifier.width(8.dp))
                            Text(fraud.warning, color = MaterialTheme.colorScheme.onErrorContainer, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp)
                        .clickable { shareArticle(context, fraud) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            Localization.get("Share Warning with Family & Friends"),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            item {
                val isCompleted = com.example.data.UserSettings.completedArticles.value.contains(fraud.title)
                
                Button(
                    onClick = {
                        if (!isCompleted) {
                            com.example.data.UserSettings.markArticleCompleted(context, fraud.title)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    enabled = !isCompleted,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = Color(0xFF06D6A0).copy(alpha = 0.5f),
                        disabledContentColor = Color.White
                    )
                ) {
                    if (isCompleted) {
                        Icon(Icons.Filled.Check, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(Localization.get("Module Completed"))
                    } else {
                        Text(Localization.get("Mark as Complete"))
                    }
                }
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

private fun shareArticle(context: android.content.Context, article: Article) {
    val preventionText = if (article.prevention.isNotEmpty()) {
        "\n\n🛡️ *Prevention Tips:*\n" + article.prevention.joinToString("\n") { "✅ $it" }
    } else ""
    
    val exampleText = if (!article.example.isNullOrBlank()) {
        "\n\n❓ *Example Scam Scenario:*\n${article.example}"
    } else ""
    
    val warningText = if (!article.warning.isNullOrBlank()) {
        "\n\n🛑 *CRITICAL WARNING:*\n${article.warning}"
    } else ""

    val shareBody = """
        🚨 *Cyber Security Warning: ${article.title}* 🚨
        
        ${article.description}$exampleText$preventionText$warningText
        
        👉 *Stay safe, share this with your near and dear ones!* Shared via Cyber Fraud Awareness App.
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Cyber Alert: ${article.title}")
        putExtra(Intent.EXTRA_TEXT, shareBody)
    }
    context.startActivity(Intent.createChooser(intent, "Share Cyber Alert Via"))
}
