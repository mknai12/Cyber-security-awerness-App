package com.example.ui

import android.os.Build
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.GeminiService
import com.example.data.Localization
import com.example.data.UserSettings
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CyberChatScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isHindi = UserSettings.isHindiState.value
    val keyboardController = LocalSoftwareKeyboardController.current

    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                text = if (isHindi) {
                    "नमस्ते! मैं आपका डिजिटल डिफेंस एआई सहायक हूँ। 🛡️\n\nआप मुझसे साइबर सुरक्षा, ऑनलाइन धोखाधड़ी (जैसे UPI स्कैम, ओटीपी शेयरिंग, व्हाट्सएप फ्रॉड), और किसी भी तरह के डिजिटल धोखे से बचने व रिकवरी के बारे में कुछ भी पूछ सकते हैं।"
                } else {
                    "Hello! I am your Cyber Security & Digital Defense AI Assistant. 🛡️\n\nAsk me anything about identifying online scams (like UPI frauds, fishing, bank scams), securing your accounts, or recovering from a cyber security incident."
                },
                isUser = false
            )
        )
    }

    var textInput by remember { mutableStateOf("") }
    var isSending by remember { mutableStateOf(false) }
    var showKeyAlert by remember { mutableStateOf(GeminiService.isApiKeyPlaceholder()) }

    val lazyListState = rememberLazyListState()

    // Suggested questions based on typical FAQs and fraud scenarios
    val suggestionsEn = listOf(
        "I was scammed! How do I get my money back?",
        "What is the National 1930 Helpline?",
        "I clicked on a phishing link of a bank. What to do?",
        "Someone hacked my WhatsApp account!",
        "How do UPI QR code scams work?",
        "How can I spot a fake job offer on WhatsApp?"
    )

    val suggestionsHi = listOf(
        "मेरे पैसे चोर हो गए! पैसे वापस कैसे पाएं?",
        "राष्ट्रीय हेल्पलाइन 1930 क्या है?",
        "मैंने बैंक के फर्जी लिंक पर क्लिक किया, क्या करूँ?",
        "मेरा व्हाट्सएप अकाउंट हैक हो गया है!",
        "UPI क्यूआर कोड स्कैम कैसे काम करता है?",
        "व्हाट्सएप पर फर्जी नौकरी के ऑफर को कैसे पहचानें?"
    )

    val activeSuggestions = if (isHindi) suggestionsHi else suggestionsEn

    // Handle scroll to bottom whenever messages list changes size
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            delay(100)
            lazyListState.animateScrollToItem(messages.size - 1)
        }
    }

    // Process a user query
    fun sendMessage(query: String) {
        if (query.trim().isEmpty() || isSending) return

        val userMsg = ChatMessage(text = query, isUser = true)
        messages.add(userMsg)
        textInput = ""
        isSending = true
        keyboardController?.hide()

        // Prepare the history list for context aware generation
        val historyList = messages.dropLast(1).map { Pair(it.text, it.isUser) }

        scope.launch {
            try {
                if (GeminiService.isApiKeyPlaceholder()) {
                    // API Key is placeholder, provide highly rigorous, localized expert response offline
                    delay(1500) // Simulate analysis delay
                    val responseText = getOfflineExpertResponse(query, isHindi)
                    messages.add(ChatMessage(text = responseText, isUser = false))
                } else {
                    // Call the secure Gemini endpoint with contextual history
                    val response = GeminiService.getChatResponse(historyList, query, isHindi)
                    messages.add(ChatMessage(text = response, isUser = false))
                }
            } catch (e: Exception) {
                // If API errors out, gracefully fall back to local offline expert response as well so service is robust
                val fallbackText = getOfflineExpertResponse(query, isHindi)
                messages.add(ChatMessage(text = fallbackText, isUser = false))
            } finally {
                isSending = false
            }
        }
    }

    val screenTitle = if (isHindi) "साइबर एआई सुरक्षा सहायक" else "Cyber AI Defense Bot"

    SimpleTopBar(screenTitle, navController) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Optional API Key Alert Banner
            if (showKeyAlert) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .border(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.LockOpen,
                                contentDescription = "Demo Mode",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "ऑफ़लाइन सुरक्षा मोड एक्टिव है" else "Offline Expert Mode Active",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHindi) {
                                "एआई मॉडल वर्तमान में विशेषज्ञ सलाह डेटाबेस का उपयोग कर रहा है। रियल-टाइम लाइव एआई अनलॉक करने के लिए सेटिंग्स में अपनी 'Gemini API Key' दर्ज करें।"
                            } else {
                                "Currently responding using offline expert directives. To unlock advanced real-time generative capabilities, configure your Gemini API Key."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { navController.navigate("settings") },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error,
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Settings, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isHindi) "कुंजी सेट अप करें" else "Setup API Key",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            TextButton(
                                onClick = { showKeyAlert = false },
                                modifier = Modifier.height(32.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = if (isHindi) "ठीक है" else "Use Offline",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Message Board
            LazyColumn(
                state = lazyListState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 12.dp)
            ) {
                items(messages, key = { it.id }) { message ->
                    ChatBubbleItem(message = message)
                }

                // AI is Typing Indicator
                if (isSending) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomEnd = 16.dp, bottomStart = 16.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                            ) {
                                Text(
                                    text = if (isHindi) "विश्लेषण किया जा रहा है..." else "Formulating response...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }

            // Quick Suggestions List (Only shows when input is empty and not currently sending)
            if (textInput.isEmpty() && !isSending) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    androidx.compose.foundation.lazy.LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(activeSuggestions) { suggestion ->
                            SuggestionChipItem(
                                suggestion = suggestion,
                                onClick = { sendMessage(suggestion) }
                            )
                        }
                    }
                }
            }

            // Footer Input Container
            Card(
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = textInput,
                        onValueChange = { textInput = it },
                        placeholder = {
                            Text(
                                text = if (isHindi) "साइबर सुरक्षा सवाल पूछें..." else "Ask about digital safety...",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chat_input_field")
                            .clip(RoundedCornerShape(24.dp)),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent,
                            errorIndicatorColor = Color.Transparent
                        ),
                        singleLine = false,
                        maxLines = 3,
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Send
                        ),
                        keyboardActions = KeyboardActions(
                            onSend = { if (textInput.isNotEmpty()) sendMessage(textInput) }
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    FloatingActionButton(
                        onClick = { if (textInput.isNotEmpty()) sendMessage(textInput) },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .size(46.dp)
                            .testTag("chat_send_button"),
                        shape = CircleShape,
                        elevation = FloatingActionButtonDefaults.elevation(0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Send Message",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubbleItem(message: ChatMessage) {
    val isUser = message.isUser
    val bubbleShape = if (isUser) {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomEnd = 0.dp, bottomStart = 16.dp)
    } else {
        RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomEnd = 16.dp, bottomStart = 16.dp)
    }

    val containerColor = if (isUser) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    val contentColor = if (isUser) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    val bubbleAlignment = if (isUser) Alignment.End else Alignment.Start

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!isUser) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .align(Alignment.Top),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = "AI Assistant",
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            horizontalAlignment = bubbleAlignment,
            modifier = Modifier.weight(1f, fill = false)
        ) {
            Box(
                modifier = Modifier
                    .clip(bubbleShape)
                    .background(containerColor)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            val date = Date(message.timestamp)
            val formatter = SimpleDateFormat("hh:mm a", Locale.getDefault())
            Text(
                text = formatter.format(date),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .align(Alignment.Top),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "User",
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
fun SuggestionChipItem(suggestion: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .clickable { onClick() }
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = suggestion,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

/**
 * Compile highly detailed, fully descriptive fallback / offline answers for cybersecurity scenarios.
 */
private fun getOfflineExpertResponse(query: String, isHindi: Boolean): String {
    val q = query.lowercase()

    if (isHindi) {
        return when {
            // Money theft, fraud recovery
            q.contains("पैसे") || q.contains("चोर") || q.contains("लूट") || q.contains("नुकसान") || q.contains("scammed") || q.contains("money") -> {
                "🔴 **त्वरित एक्शन निर्देश (शार्प सुरक्षा सहायता):**\n\nअगर आपके साथ किसी वित्तीय धोखाधड़ी से पैसे चोरी हुए हैं, तो तुरंत ये कदम उठाएं:\n\n" +
                        "1️⃣ **हेल्पलाइन 1930 पर कॉल करें:** तुरंत '1930' राष्ट्रीय साइबर अपराध हेल्पडेस्क पर डायल करें। शुरुआती 1-2 घंटों (गोल्डन ऑवर) में शिकायत दर्ज होने पर पुलिस जालसाज के खाते को फ्रीज कर सकती है।\n" +
                        "2️⃣ **सरकारी पोर्टल:** [cybercrime.gov.in](https://cybercrime.gov.in) पर जाकर अपनी शिकायत पूरी जानकारी और लेन-देन सहायक स्क्रीनशॉट के साथ सबमिट करें।\n" +
                        "3️⃣ **बैंक को सूचित करें:** अपने बैंक को तुरंत फोन कर क्रेडिट/डेबिट कार्ड, यूपीआई ब्लॉक करवाएं।\n" +
                        "4️⃣ **प्रूफ सुरक्षित करें:** सभी व्हाट्सएप चैट्स, बैंक एसएमएस अलर्ट और भुगतान रसीद का स्क्रीनशॉट लें। इन्हें सबूत के तौर पर इस्तेमाल किया जाएगा।"
            }
            // 1930 Helpline query
            q.contains("1930") || q.contains("हेल्पलाइन") || q.contains("helpline") -> {
                "📞 **राष्ट्रीय साइबर अपराध हेल्पलाइन (1930):**\n\nयह भारत सरकार और राज्य पुलिस विभागों द्वारा संचालित एक त्वरित सुरक्षा सेवा है जो वित्तीय साइबर अपराधों के पीड़ितों को त्वरित राहत देती है।\n\n" +
                        "📢 **यह कैसे काम करती है?**\n" +
                        "• जैसे ही आप 1930 डायल करते हैं, आपसे बुनियादी विवरण (लेन-देन आईडी, बैंक का नाम, दिनांक) पूछा जाता है।\n" +
                        "• पुलिस सीधे उन बैंक/कूरियर खातों से संपर्क बनाती है जहां आपके पैसे स्थानांतरित किए गए हैं।\n" +
                        "• उनके पोर्टल के माध्यम से पैसे को आगे के बैंक खातों में जाने से रोक दिया जाता है (फ्रीज कर दिया जाता है)।"
            }
            // Phishing links
            q.contains("लिंक") || q.contains("फर्जी") || q.contains("क्लिक") || q.contains("link") || q.contains("phishing") -> {
                "⚠️ **फर्जी/धोखाधड़ लिंक क्लिक होने पर सुरक्षा उपाय:**\n\nयदि आपने गलती से किसी संदिग्ध बैंकिंग या लॉटरी लिंक पर क्लिक किया है, तो आपको बिना घबराए निम्नलिखित कदम उठाने चाहिए:\n\n" +
                        "1️⃣ **इंटरनेट डिस्कनेक्ट करें:** फौरन फोन का वाई-फाई और मोबाइल डेटा बंद कर दें ताकि बैकग्राउंड डेटा ट्रांसमिशन रुक सके।\n" +
                        "2️⃣ **कोई डेटा न भरें:** यदि लिंक कोई फॉर्म (जैसे बैंक केवाईसी या क्रेडेंशियल लॉगिन) खोल रहा है, तो कोई पासवर्ड या ओटीपी दर्ज न करें।\n" +
                        "3️⃣ **पासवर्ड बदलें:** किसी दूसरे सुरक्षित डिवाइस से अपने ईमेल और नेट बैंकिंग क्रेडेंशियल तुरंत बदल लें।\n" +
                        "4️⃣ **मैलवेयर स्कैन:** फोन को 'Play Protect' से स्कैन करें और सेटिंग्स में जाकर जांचें कि हाल ही में कोई अनजान ऐप इंस्टॉल तो नहीं हुआ है।"
            }
            // WhatsApp hacked
            q.contains("whatsapp") || q.contains("व्हाट्सएप") || q.contains("हैक") || q.contains("hack") -> {
                "📱 **व्हाट्सएप हैक / रिकवरी गाइड:**\n\nयदि आपका व्हाट्सएप किसी अन्य फोन में चल रहा है या हैक हो गया है:\n\n" +
                        "1️⃣ **फोन नंबर सत्यापन:** अपने फोन में व्हाट्सएप को दोबारा खोलें और अपना नंबर भरकर सत्यापित करें (एसएमएस के माध्यम से आने वाला 6-अंकों का कोड दर्ज करें)। ऐसा करते ही हैकर का अकाउंट बंद हो जाएगा।\n" +
                        "2️⃣ **टू-स्टेप वेरिफिकेशन (2FA) चालू करें:** व्हाट्सएप सेटिंग्स -> अकाउंट -> टू-स्टेप वेरिफिकेशन में जाकर 6-अंकों का पिन सेट करें। इससे आपकी सुरक्षा बढ़ जाएगी।\n" +
                        "3️⃣ **लिंक किए गए डिवाइस जांचें:** सेटिंग्स में 'Linked Devices' पर जाएं और किसी भी अनजान कंप्यूटर या ब्राउज़र लॉगिन को तुरंत रिमूव (Log out) कर दें।"
            }
            // UPI scams
            q.contains("upi") || q.contains("क्यूआर") || q.contains("qr") -> {
                "💸 **UPI और क्यूआर (QR) कोड धोखाधड़ी की सबसे बड़ी सच्चाई:**\n\n" +
                        "💡 **गोल्डन रूल:** आपको कभी भी पैसे **प्राप्त (Receive)** करने के लिए अपना यूपीआई पिन दर्ज करने या क्यूआर (QR) कोड स्कैन करने की आवश्यकता नहीं होती है। \n\n" +
                        "🚫 **यूपीआई सुरक्षित रखने की सलाह:**\n" +
                        "• यूपीआई पिन केवल पैसे **भेजने (Send)** या अपने बैंक बैलेंस की जांच करने के लिए होता है।\n" +
                        "• यदि कोई ओएलएक्स या इंस्टाग्राम खरीददार आपको क्यूआर कोड भेजकर कहता है कि 'पैसे लेने के लिए स्कैन करें', तो वह 100% धोखेबाज है।"
            }
            // Fake jobs
            q.contains("नौकरी") || q.contains("जॉब") || q.contains("job") || q.contains("task") || q.contains("यूट्यूब") -> {
                "👔 **व्हाट्सएप/टेलीग्राम जॉब टास्क फ्रॉड से बचें:**\n\nआजकल टेलीग्राम पर 'यूट्यूब वीडियो लाइक करें और पैसे कमाएं' या 'गूगल मैप्स रिव्यू करें' जैसे पार्ट-टाइम जॉब के ऑफर बहुत तेजी से फैल रहे हैं।\n\n" +
                        "🚨 **स्कैमर की चाल समझें:**\n" +
                        "• शुरू में वे आपको विश्वास दिलाने के लिए ₹150 - ₹500 का भुगतान करते हैं।\n" +
                        "• बाद में आपको अधिक कमीशन कमाने के बहाने 'वीआईपी टास्क' के लिए पैसे जमा करने को कहा जाता है।\n" +
                        "• ध्यान रखें: कोई भी वैध कंपनी नौकरी देने के पहले पैसे नहीं मांगती है। इसे टास्क स्कैम कहा जाता है।"
            }
            // Default generic fallback
            else -> {
                "💡 **साइबर सुरक्षा सुरक्षात्मक गाइड:**\n\nधन्यवाद आपका प्रश्न पूछने के लिए। डिजिटल दुनिया में सुरक्षित रहने के लिए हमेशा निम्नलिखित बातों का ध्यान रखें:\n\n" +
                        "• **ओटीपी (OTP):** अपना वन-टाइम पासवर्ड किसी के भी साथ साझा न करें। बैंक अधिकारी या कस्टमर केयर कभी फोन पर ओटीपी नहीं मांगते।\n" +
                        "• **कस्टमर केयर नंबर:** किसी भी ब्रांड या बैंक का कस्टमर केयर नंबर खोजने के लिए गूगल सर्च का उपयोग सीधे न करें; सीधे उनकी आधिकारिक मोबाइल ऐप या वेबसाइट पर जाएं।\n" +
                        "• **हेल्पलाइन 1930:** किसी भी ऑनलाइन धोखाधड़ी के शिकार होने पर तुरंत 1930 नंबर पर कॉल कर रिपोर्ट दर्ज कराएं।"
            }
        }
    } else {
        return when {
            // Money theft, fraud recovery
            q.contains("money") || q.contains("scat") || q.contains("scammed") || q.contains("stolen") || q.contains("lost") || q.contains("theft") || q.contains("transaction") -> {
                "🔴 **CRITICAL EMERGENCY DIRECTIVES (MONEY LOSS RECOVERY):**\n\nIf you have lost money to a digital fraudster, you must execute these immediate defenses:\n\n" +
                        "1️⃣ **Dial 1930 Immediately:** Call the National Cyber Crime Helpline '1930' immediately. This service increases the chances of freezing the stolen funds within the critical 'Golden Hour' (first 1-2 hours) before the scammer moves the funds.\n" +
                        "2️⃣ **Register Official Complaint:** Submit a comprehensive visual report with transaction IDs, receipts, and screenshots on the official central government portal: [cybercrime.gov.in](https://cybercrime.gov.in).\n" +
                        "3️⃣ **Freeze Bank Accounts:** Contact your bank's dedicated anti-fraud helpline to immediately freeze your bank cards, internet banking access, and UPI bindings.\n" +
                        "4️⃣ **Preserve Evidence:** Retain all chat records (WhatsApp/Telegram), suspicious URLs, incoming call logs, and SMS receipts as formal forensic evidence."
            }
            // 1930 Helpline query
            q.contains("1930") || q.contains("helpline") || q.contains("portal") -> {
                "📞 **About the National 1930 Helpline:**\n\n1930 is the official emergency response helpline setup by India's Ministry of Home Affairs (MHA) and coordinated with state police and financial platforms to block payments of victims in real-time.\n\n" +
                        "⚙️ **How it Functions:**\n" +
                        "• Once dialed, police operators instantly register details inside the national network portal connected with banking servers.\n" +
                        "• The flow of the transacted money is digitally tracked. If the funds have reached other accounts or digital wallets but have not yet been withdrawn, the portal instructs the target bank to freeze the recipient bank accounts immediately."
            }
            // Phishing links
            q.contains("link") || q.contains("phishing") || q.contains("click") || q.contains("site") || q.contains("website") -> {
                "⚠️ **Emergency Phishing Incident Containment:**\n\nIf you have accidentally tapped on a mock bank login or suspicious link:\n\n" +
                        "1️⃣ **Kill Network Connection:** Go to phone notifications and toggle on 'Airplane Mode' or switch off Wi-Fi/Mobile Data immediately to suspend spyware/remote control payloads.\n" +
                        "2️⃣ **Do NOT input sensitive data:** If the opened page is a login field or OTP input form, immediately close it without typing anything.\n" +
                        "3️⃣ **Reset Credentials immediately:** From a different, verified, and secure device, change your net banking passwords, associated emails, and active credentials.\n" +
                        "4️⃣ **Run Heuristic Scans:** Run Google Play Protect on your Android phone and verify your local installed apps to ensure no remote desktop tool (e.g., AnyDesk, TeamViewer) was sideloaded."
            }
            // WhatsApp hacked
            q.contains("whatsapp") || q.contains("hacked") || q.contains("hack") || q.contains("otp") -> {
                "📱 **WhatsApp Takeover Recovery Protocol:**\n\nIf your WhatsApp has been seized or is active on an unauthorized device:\n\n" +
                        "1️⃣ **Verify via native SMS code:** Open WhatsApp on your device and attempt to verify your cellphone number using the standard 6-digit registration code sent via real SMS. Entering this code automatically logs out all intruders.\n" +
                        "2️⃣ **Activate 2-Factor Authentication:** If logged in, go to WhatsApp Settings -> Account -> Two-Step Verification, and set up a custom secret 6-digit PIN. This strictly prevents future malicious registrations.\n" +
                        "3️⃣ **Inspect Logged devices:** Tap on 'Linked Devices' in top settings, inspect all authorized browsers or sessions, and select 'Log out' from all suspicious devices."
            }
            // UPI scams
            q.contains("upi") || q.contains("qr") || q.contains("gpay") || q.contains("phonepe") -> {
                "💸 **Critical Rule of UPI Transactions:**\n\n💡 **GOLDEN PRINCIPLE:** You NEVER need to enter your UPI PIN or scan a QR code to **RECEIVE** money into your bank account.\n\n" +
                        "🚫 **How Scammers Bait You:**\n" +
                        "• Scam buyers on OLX, Facebook, or Instagram will fake interest in your products and send you a QR code claiming they are sending you advanced deposits.\n" +
                        "• Scanning it and entering your 4/6-digit secret UPI PIN WILL deduct funds from your account instantly. Remember: UPI PIN is strictly an outgoing transaction authorization key!"
            }
            // Fake jobs
            q.contains("job") || q.contains("task") || q.contains("earn") || q.contains("work from home") || q.contains("part time") || q.contains("youtube") -> {
                "👔 **Recognizing WhatsApp/Telegram 'Task-Part Time' Scams:**\n\nScammers are targeting job-seekers via cold SMS/WhatsApp offers. They offer 'Like YouTube videos and get paid ₹50/video' task opportunities.\n\n" +
                        "🚨 **Scam Lifecycle:**\n" +
                        "• **Stage 1 (Bait):** They pay you a legitimate ₹200 to establish trust.\n" +
                        "• **Stage 2 (Bribe/VIP Task):** They shift you to a Telegram group and ask for ₹2,000 to unlock high-yield trading commissions.\n" +
                        "• **Stage 3 (Lockout):** Once you deposit larger sums (e.g., ₹20,000+), they block you."
            }
            // Default generic fallback
            else -> {
                "💡 **Quick Cyber Security Checklist:**\n\nTo retain premium security for all digital accounts, ensure you follow these default measures:\n\n" +
                        "• **Never Share passwords/OTPs:** No authentic bank or government entity will ever dial you requesting PINs or OTPs over phone lines.\n" +
                        "• **Beware Google Customer Care Numbers:** Scammers upload fake support numbers on Google Maps listing blocks. Always contact support from inside localized official apps.\n" +
                        "• **Report Immediately:** For general incidents, dial '1930' immediately to raise state/central alarms."
            }
        }
    }
}
