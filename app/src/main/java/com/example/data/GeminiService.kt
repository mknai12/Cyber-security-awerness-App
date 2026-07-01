package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class AssessmentResult(
    val riskLevel: String, // "LOW", "MEDIUM", "HIGH", "CRITICAL"
    val score: Int,       // 0 to 100
    val category: String, // e.g. "Phishing Website", "Job Offer Scam", "Safe URL"
    val patterns: List<String>,
    val explanation: String,
    val actions: List<String>
)

object GeminiService {
    private const val TAG = "GeminiService"
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    // Retrieve API key safely
    fun getApiKey(): String {
        val customKey = try { com.example.data.UserSettings.customApiKey.value } catch (e: Exception) { "" }
        if (customKey.isNotEmpty()) {
            return customKey
        }
        return try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }
    }

    fun isApiKeyPlaceholder(): Boolean {
        val key = getApiKey()
        return key.isEmpty() || key == "MY_GEMINI_API_KEY" || key.contains("PLACEHOLDER")
    }

    /**
     * Sends the URL or Email subject to Gemini for cyber risk assessment.
     * @param input The text provided by the user (URL or subject)
     * @param type Either "URL" or "EMAIL_SUBJECT"
     * @param isHindi Whether translation is required in Hindi
     */
    suspend fun assessRisk(
        input: String,
        type: String,
        isHindi: Boolean
    ): AssessmentResult = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (isApiKeyPlaceholder()) {
            throw IllegalStateException("API_KEY_NOT_CONFIGURED")
        }

        val promptLanguageInstruction = if (isHindi) {
            "You MUST write all textual fields (category, explanation, patterns, actions) in clean, readable Hindi. Choose appropriate Hindi translations for terms (e.g. use 'खतरा' or 'जोखिम' for risk)."
        } else {
            "You MUST write all textual fields in clean, helpful English."
        }

        val systemPrompt = """
            You are an elite cyber forensics and anti-phishing AI expert. Your task is to analyze the suspicious input text from a security perspective and output a highly logical safety risk assessment.
            The user will provide either a 'URL' or an 'EMAIL_SUBJECT'.
            You must inspect it for common fraud, scam, or trickery indicators:
            - For URLs: Look for lookalike branding (typosquatting like 'sbi-bank-login.com'), insecure HTTP, weird domain endings (TLDs), excessive subdomains, or structures commonly used in fake refund, lottery, or KYC-update scams.
            - For Email Subjects: Look for urgency emotional triggers ("Immediate Action Required", "Account Suspended"), artificial scarcity, massive cash lottery announcements ("KBC Lottery Winner"), brand impersonation, fake invoice receipts, or job application bait.

            $promptLanguageInstruction

            You MUST strictly return a valid JSON object ONLY. Do NOT enclose it in markdown blocks like ```json ... ```. Do NOT write any introduction or conclusion.
            The JSON object format must exactly be:
            {
              "riskLevel": "LOW" or "MEDIUM" or "HIGH" or "CRITICAL",
              "score": [Integer between 0 and 100 representing risk intensity, 0 being perfectly safe, 100 being guaranteed dangerous scam],
              "category": "[A concise category name of the fraud/security state in chosen language, max 4 words]",
              "patterns": ["[Scam/Trust Pattern 1 detected]", "[Scam/Trust Pattern 2 detected]"],
              "explanation": "[A thorough 2-3 sentence logical explanation or deduction details on why this is unsafe or safe in chosen language]",
              "actions": ["[Step-by-step protective action 1]", "[Step-by-step protective action 2]"]
            }
        """.trimIndent()

        val userPrompt = "Analyze the following $type: \"$input\""

        val requestJsonString = """
            {
              "contents": [
                {
                  "parts": [
                    {
                      "text": ${JSONObject.quote(systemPrompt + "\n\n" + userPrompt)}
                    }
                  ]
                }
              ],
              "generationConfig": {
                "responseMimeType": "application/json",
                "temperature": 0.1
              }
            }
        """.trimIndent()

        val mediaType = "application/json; charset=utf-8".toMediaType()
        val body = requestJsonString.toRequestBody(mediaType)

        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey"

        val request = Request.Builder()
            .url(url)
            .post(body)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val code = response.code
                    val errorBody = response.body?.string() ?: ""
                    Log.e(TAG, "Gemini API error ($code): $errorBody")
                    throw RuntimeException("API_ERROR_$code")
                }

                val responseBody = response.body?.string() ?: throw RuntimeException("EMPTY_RESPONSE")
                Log.d(TAG, "Response: $responseBody")

                val rootJson = JSONObject(responseBody)
                val candidates = rootJson.getJSONArray("candidates")
                if (candidates.length() == 0) {
                    throw RuntimeException("NO_CANDIDATES")
                }
                
                val firstCandidate = candidates.getJSONObject(0)
                val responseContentTarget = firstCandidate.getJSONObject("content")
                val parts = responseContentTarget.getJSONArray("parts")
                if (parts.length() == 0) {
                    throw RuntimeException("NO_PARTS")
                }
                
                val rawText = parts.getJSONObject(0).getString("text")
                Log.d(TAG, "Clean Gemini Response JSON Text: $rawText")

                // Parse the clean response JSON returned by Gemini
                val assessmentJson = JSONObject(rawText.trim())
                
                val riskLevel = assessmentJson.optString("riskLevel", "MEDIUM")
                val score = assessmentJson.optInt("score", 50)
                val category = assessmentJson.optString("category", if (isHindi) "धोखाधड़ी संदर्भ" else "Fraud Suspect")
                
                val patternsArray = assessmentJson.optJSONArray("patterns") ?: JSONArray()
                val patterns = mutableListOf<String>()
                for (i in 0 until patternsArray.length()) {
                    patterns.add(patternsArray.getString(i))
                }
                
                val explanation = assessmentJson.optString(
                    "explanation", 
                    if (isHindi) "इनपुट संदर्भ में अवांछित पैटर्न नजर आ रहे हैं।" else "Input contents contain suspicious indicators."
                )
                
                val actionsArray = assessmentJson.optJSONArray("actions") ?: JSONArray()
                val actions = mutableListOf<String>()
                for (i in 0 until actionsArray.length()) {
                    actions.add(actionsArray.getString(i))
                }

                AssessmentResult(
                    riskLevel = riskLevel.uppercase().trim(),
                    score = score,
                    category = category,
                    patterns = patterns,
                    explanation = explanation,
                    actions = actions
                )
            }
        } catch (e: Exception) {
            Log.e(TAG, "Assessment failed: ${e.message}", e)
            throw e
        }
    }

    /**
     * Handles stateful cybersecurity Q&A using the Gemini API.
     * @param history List of previous chat turns as Pair<MessageText, IsUser>
     * @param latestMessage The latest question asked by the user
     * @param isHindi Whether to respond in Hindi or English
     */
    suspend fun getChatResponse(
        history: List<Pair<String, Boolean>>,
        latestMessage: String,
        isHindi: Boolean
    ): String = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (isApiKeyPlaceholder()) {
            throw IllegalStateException("API_KEY_NOT_CONFIGURED")
        }

        val languageInstruction = if (isHindi) {
            "You MUST speak, explain, and answer entirely in clean, supportive, polite, and authentic Hindi. If using technical cyber terms (like OTP, URL, phishing, hacking, recovery), write them in high-clarity Devanagari or English in brackets if needed, so common citizens can understand."
        } else {
            "You MUST explain and answer entirely in clear, helpful, supportive, and descriptive English suitable for standard non-technical users."
        }

        val systemPrompt = """
            You are 'Cyber Shield AI Bot', a helpful, compassionate, and highly skilled expert assistant specializing in cybersecurity and anti-fraud advisory.
            Your exact goal is to answer FAQs regarding digital security, identify common fraud (like UPI scams, lottery traps, phishing, job scams, sextortion, fake customer support), and provide step-by-step guidance on how victims can handle specific fraud scenarios.

            - **CRITICAL ADVICE RULE**: If the user is a victim of active monetary fraud, always tell them immediately in strong bold letters to dial the National Cyber Crime Helpline '1930' or register a complaint on 'cybercrime.gov.in' within the 'Golden Hour' (first 1-2 hours) to freeze the fraudster's accounts!
            - **COMPASSIONATE TONALITY**: Cyber fraud causes immense mental distress; always be supportive, calm the user down, and offer reassurance.
            - Keep your responses structured with bullet points or numbered lists where possible for high readability.
            - Do not talk about topics completely unrelated to cybersecurity or general computing safety. If a user asks a general trivia question or off-topic question, politely redirect them to digital safety.

            $languageInstruction
        """.trimIndent()

        val contentsArray = JSONArray()

        // Add history
        for (turn in history) {
            val roleObj = JSONObject().apply {
                put("role", if (turn.second) "user" else "model")
                put("parts", JSONArray().apply {
                    put(JSONObject().apply { put("text", turn.first) })
                })
            }
            contentsArray.put(roleObj)
        }

        // Add latest message
        contentsArray.put(JSONObject().apply {
            put("role", "user")
            put("parts", JSONArray().apply {
                put(JSONObject().apply { put("text", latestMessage) })
            })
        })

        val requestJson = JSONObject().apply {
            put("contents", contentsArray)
            put("generationConfig", JSONObject().apply {
                put("temperature", 0.7)
            })
            put("systemInstruction", JSONObject().apply {
                put("parts", JSONArray().apply {
                    put(JSONObject().apply { put("text", systemPrompt) })
                })
            })
        }

        val mediaType = "application/json; charset=utf-8".toMediaType()
        val body = requestJson.toString().toRequestBody(mediaType)

        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey"

        val request = Request.Builder()
            .url(url)
            .post(body)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val code = response.code
                    val errorBody = response.body?.string() ?: ""
                    Log.e(TAG, "Gemini Chat API error ($code): $errorBody")
                    throw RuntimeException("API_ERROR_$code")
                }

                val responseBody = response.body?.string() ?: throw RuntimeException("EMPTY_RESPONSE")
                val rootJson = JSONObject(responseBody)
                val candidates = rootJson.getJSONArray("candidates")
                if (candidates.length() == 0) {
                    throw RuntimeException("NO_CANDIDATES")
                }
                
                val firstCandidate = candidates.getJSONObject(0)
                val responseContentTarget = firstCandidate.getJSONObject("content")
                val parts = responseContentTarget.getJSONArray("parts")
                if (parts.length() == 0) {
                    throw RuntimeException("NO_PARTS")
                }
                
                parts.getJSONObject(0).getString("text")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Gemini Chat failed: ${e.message}", e)
            throw e
        }
    }
}
