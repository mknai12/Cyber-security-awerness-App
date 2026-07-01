package com.example.data

import android.content.Context
import androidx.compose.runtime.mutableStateOf

object UserSettings {
    private const val PREFS_NAME = "cyber_fraud_settings"
    private const val KEY_THEME = "app_theme_mode" // "system", "light", "dark"
    private const val KEY_LANG = "app_language_mode" // "en" or "hi"
    private const val KEY_HIGH_SCORE = "quiz_high_score"
    private const val KEY_ONBOARDING = "app_onboarding_completed"
    private const val KEY_TOUR = "app_tour_completed"
    private const val KEY_COMPLETED = "app_completed_articles"
    private const val KEY_INITIAL_SETUP = "app_initial_setup_completed"
    private const val KEY_CUSTOM_API_KEY = "custom_gemini_api_key"
    private const val KEY_TOTAL_URL_SCANS = "total_url_scans_v2"
    private const val KEY_NEUTRALIZED_URL_SCANS = "neutralized_url_scans_v2"
    private const val KEY_SOUND_EFFECTS_ENABLED = "sound_effects_enabled"

    // Runtime state that Jetpack Compose can observe
    val isDarkModeState = mutableStateOf(true)
    val isHindiState = mutableStateOf(false)
    var highScore = mutableStateOf(0)
    val isOnboardingCompleted = mutableStateOf(false)
    val isTourCompleted = mutableStateOf(false)
    val isInitialSetupCompleted = mutableStateOf(false)
    val completedArticles = mutableStateOf<Set<String>>(emptySet())
    val customApiKey = mutableStateOf("")
    val totalUrlScans = mutableStateOf(245)
    val neutralizedUrlScans = mutableStateOf(231)
    val soundEffectsEnabled = mutableStateOf(true)

    fun initialize(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        
        // Default to dark mode for cyber security theme, but load what is saved
        val savedTheme = prefs.getString(KEY_THEME, "dark")
        isDarkModeState.value = (savedTheme == "dark")
        
        val savedLang = prefs.getString(KEY_LANG, "en")
        isHindiState.value = (savedLang == "hi")
        
        highScore.value = prefs.getInt(KEY_HIGH_SCORE, 0)
        isOnboardingCompleted.value = prefs.getBoolean(KEY_ONBOARDING, false)
        isTourCompleted.value = prefs.getBoolean(KEY_TOUR, false)
        isInitialSetupCompleted.value = prefs.getBoolean(KEY_INITIAL_SETUP, false)
        completedArticles.value = prefs.getStringSet(KEY_COMPLETED, emptySet()) ?: emptySet()
        customApiKey.value = prefs.getString(KEY_CUSTOM_API_KEY, "") ?: ""
        totalUrlScans.value = prefs.getInt(KEY_TOTAL_URL_SCANS, 245)
        neutralizedUrlScans.value = prefs.getInt(KEY_NEUTRALIZED_URL_SCANS, 231)
        soundEffectsEnabled.value = prefs.getBoolean(KEY_SOUND_EFFECTS_ENABLED, true)
    }

    fun setDarkMode(context: Context, dark: Boolean) {
        isDarkModeState.value = dark
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_THEME, if (dark) "dark" else "light").apply()
    }

    fun setHindiMode(context: Context, hindi: Boolean) {
        isHindiState.value = hindi
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LANG, if (hindi) "hi" else "en").apply()
    }

    fun saveHighScore(context: Context, score: Int) {
        if (score > highScore.value) {
            highScore.value = score
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit().putInt(KEY_HIGH_SCORE, score).apply()
        }
    }

    fun setOnboardingCompleted(context: Context, completed: Boolean) {
        isOnboardingCompleted.value = completed
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ONBOARDING, completed).apply()
    }

    fun setTourCompleted(context: Context, completed: Boolean) {
        isTourCompleted.value = completed
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_TOUR, completed).apply()
    }

    fun markArticleCompleted(context: Context, title: String) {
        val current = completedArticles.value.toMutableSet()
        current.add(title)
        completedArticles.value = current
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putStringSet(KEY_COMPLETED, current).apply()
    }

    fun setInitialSetupCompleted(context: Context, completed: Boolean) {
        isInitialSetupCompleted.value = completed
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_INITIAL_SETUP, completed).apply()
    }

    fun saveCustomApiKey(context: Context, key: String) {
        customApiKey.value = key
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_CUSTOM_API_KEY, key).apply()
    }

    fun recordNewScan(context: Context, isDangerous: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        totalUrlScans.value += 1
        prefs.edit().putInt(KEY_TOTAL_URL_SCANS, totalUrlScans.value).apply()
        
        if (isDangerous) {
            neutralizedUrlScans.value += 1
            prefs.edit().putInt(KEY_NEUTRALIZED_URL_SCANS, neutralizedUrlScans.value).apply()
        }
    }

    fun setSoundEffectsEnabled(context: Context, enabled: Boolean) {
        soundEffectsEnabled.value = enabled
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_SOUND_EFFECTS_ENABLED, enabled).apply()
    }
}
