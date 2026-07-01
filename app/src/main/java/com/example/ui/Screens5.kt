package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.AppData
import com.example.data.Localization

@Composable
fun ArticleScreen(navController: NavController, titleKey: String) {
    val originalArticle = AppData.fraudTypes.find { it.title == titleKey }
    
    if (originalArticle == null) {
        SimpleTopBar("Article Not Found", navController) { padding ->
            Box(Modifier.padding(padding).fillMaxSize()) {
                Text("Content not available.")
            }
        }
        return
    }

    val article = Localization.translateArticle(originalArticle)

    SimpleTopBar(article.title, navController) { padding ->
        var isVisible by remember { mutableStateOf(false) }
        LaunchedEffect(Unit) { isVisible = true }

        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(animationSpec = tween(500)) + slideInVertically(initialOffsetY = { 50 })
        ) {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1550751827-4bd374c3f58b?auto=format&fit=crop&w=1200&q=80",
                    contentDescription = "Article Header",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )

                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = article.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(24.dp))

            if (article.example != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Example Scenario", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(8.dp))
                        Text(article.example, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(Modifier.height(24.dp))
            }

            Text("Prevention Steps", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
            article.prevention.forEach { step ->
                Row(Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Outlined.Lightbulb, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.secondary)
                    Spacer(Modifier.width(8.dp))
                    Text(step, style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(Modifier.height(24.dp))
            if (article.warning != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(Modifier.padding(16.dp)) {
                        Icon(Icons.Filled.Warning, contentDescription = "Warning", tint = MaterialTheme.colorScheme.onErrorContainer)
                        Spacer(Modifier.width(8.dp))
                        Text(article.warning, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(32.dp))
            }

            val context = androidx.compose.ui.platform.LocalContext.current
            val isCompleted = com.example.data.UserSettings.completedArticles.value.contains(originalArticle.title)
            
            Button(
                onClick = {
                    if (!isCompleted) {
                        com.example.data.UserSettings.markArticleCompleted(context, originalArticle.title)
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
                    Icon(Icons.Filled.CheckCircle, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Module Completed")
                } else {
                    Text("Mark as Complete")
                }
            }
            Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun PrivacyPolicyScreen(navController: NavController) {
    val isHindi = com.example.data.UserSettings.isHindiState.value
    
    val title = if (isHindi) "गोपनीयता नीति" else "Privacy Policy"
    val content = if (isHindi) """
        साइबर फ्रॉड अवेयरनेस ऐप में आपका स्वागत है। हम आपकी गोपनीयता का सम्मान करते हैं।
        
        1. व्यक्तिगत जानकारी का संग्रह:
        यह ऐप आपको साइबर सुरक्षा के बारे में शिक्षित करने के लिए डिज़ाइन किया गया है। हम आपके डिवाइस से कोई भी व्यक्तिगत रूप से पहचान योग्य जानकारी (PII) एकत्र, संग्रहीत या साझा नहीं करते हैं। सभी डेटा और सेटिंग्स (जैसे भाषा वरीयताएँ और डार्क मोड) आपके डिवाइस पर स्थानीय रूप से सहेजे जाते हैं।
        
        2. इंटरनेट और नेटवर्क की जानकारी:
        लाइव साइबर समाचार (Cyber News) लाने के लिए, ऐप बाहरी समाचार फ़ीड (RRS/JSON) से जुड़ता है। यह प्रक्रिया केवल समाचार लेखों को प्राप्त करती है और आपके डिवाइस का कोई भी डेटा बाहरी सर्वर को नहीं भेजती है।
        
        3. ऐप अनुमतियाँ:
        - इंटरनेट (INTERNET): बाहरी समाचार फ़ीड प्राप्त करने के लिए।
        - सूचनाएं (POST_NOTIFICATIONS): आपको दैनिक साइबर सुरक्षा सुझाव और अलर्ट भेजने के लिए।
        हम आपके कैमरा, संपर्कों, स्थान या गैलरी तक नहीं पहुँचते हैं।
        
        4. विश्लेषिकी और ट्रैकिंग:
        हम आपकी साख को ट्रैक करने या किसी तीसरे पक्ष को डेटा बेचने के लिए कोई ट्रैकिंग सॉफ्टवेयर का उपयोग नहीं करते हैं।
        
        5. नीति में परिवर्तन:
        हम समय-समय पर इस गोपनीयता नीति को अपडेट कर सकते हैं। आप किसी भी बदलाव के लिए समय-समय पर इस पृष्ठ की समीक्षा कर सकते हैं।
        
        संपर्क करें: यदि इस गोपनीयता नीति के बारे में आपके कोई प्रश्न हैं, तो कृपया डेवलपर से संपर्क करें।
    """.trimIndent() else """
        Welcome to the Cyber Fraud Awareness App. We respect your privacy.
        
        1. Collection of Personal Information:
        This app is designed to educate you about cybersecurity. We do NOT collect, store, or share any personally identifiable information (PII) from your device. All data and settings (like language preferences and dark mode) are saved locally on your device.
        
        2. Internet and Network Information:
        To bring you live Cyber News, the app connects to external news feeds (RSS/JSON). This process only fetches news articles and does not send any of your device data to external servers.
        
        3. App Permissions:
        - INTERNET: Required to fetch external news feeds.
        - POST_NOTIFICATIONS: Required to send you daily cybersecurity tips and alerts.
        We do not access your camera, contacts, location, or gallery.
        
        4. Analytics and Tracking:
        We do not use any tracking software to monitor your activity or sell data to third parties.
        
        5. Changes to Policy:
        We may update this Privacy Policy from time to time. You are advised to review this page periodically for any changes.
        
        Contact Us: If you have any questions about this Privacy Policy, please contact the developer.
    """.trimIndent()

    SimpleTopBar(title, navController) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(32.dp))
        }
    }
}
