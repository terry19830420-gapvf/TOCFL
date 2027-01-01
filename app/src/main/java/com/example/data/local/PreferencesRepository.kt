package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.tocflPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "tocfl_settings")

data class UserSettings(
    val showPinyin: Boolean = true,
    val showZhuyin: Boolean = true,
    val showVietnameseHints: Boolean = true,
    val speechRate: Float = 0.9f,
    val selectedLevelCode: String = "A1",
    val targetLevelCode: String = "B1",
    val seenQuestionIds: Set<String> = emptySet(),
    val wrongQuestionIds: Set<String> = emptySet()
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val SHOW_PINYIN = booleanPreferencesKey("show_pinyin")
        val SHOW_ZHUYIN = booleanPreferencesKey("show_zhuyin")
        val SHOW_VI_HINTS = booleanPreferencesKey("show_vi_hints")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SELECTED_LEVEL = stringPreferencesKey("selected_level")
        val TARGET_LEVEL = stringPreferencesKey("target_level")
        val SEEN_QUESTION_IDS = stringSetPreferencesKey("seen_question_ids")
        val WRONG_QUESTION_IDS = stringSetPreferencesKey("wrong_question_ids")
    }

    val settingsFlow: Flow<UserSettings> = context.tocflPrefsDataStore.data.map { prefs ->
        UserSettings(
            showPinyin = prefs[Keys.SHOW_PINYIN] ?: true,
            showZhuyin = prefs[Keys.SHOW_ZHUYIN] ?: true,
            showVietnameseHints = prefs[Keys.SHOW_VI_HINTS] ?: true,
            speechRate = prefs[Keys.SPEECH_RATE] ?: 0.9f,
            selectedLevelCode = prefs[Keys.SELECTED_LEVEL] ?: "A1",
            targetLevelCode = prefs[Keys.TARGET_LEVEL] ?: "B1",
            seenQuestionIds = prefs[Keys.SEEN_QUESTION_IDS] ?: emptySet(),
            wrongQuestionIds = prefs[Keys.WRONG_QUESTION_IDS] ?: emptySet()
        )
    }

    suspend fun setShowPinyin(enabled: Boolean) {
        context.tocflPrefsDataStore.edit { it[Keys.SHOW_PINYIN] = enabled }
    }

    suspend fun setShowZhuyin(enabled: Boolean) {
        context.tocflPrefsDataStore.edit { it[Keys.SHOW_ZHUYIN] = enabled }
    }

    suspend fun setShowVietnameseHints(enabled: Boolean) {
        context.tocflPrefsDataStore.edit { it[Keys.SHOW_VI_HINTS] = enabled }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.tocflPrefsDataStore.edit { it[Keys.SPEECH_RATE] = rate }
    }

    suspend fun setSelectedLevel(levelCode: String) {
        context.tocflPrefsDataStore.edit { it[Keys.SELECTED_LEVEL] = levelCode }
    }

    suspend fun setTargetLevel(levelCode: String) {
        context.tocflPrefsDataStore.edit { it[Keys.TARGET_LEVEL] = levelCode }
    }

    suspend fun recordExamOutcome(correctIds: Set<String>, wrongIds: Set<String>) {
        context.tocflPrefsDataStore.edit { prefs ->
            val currentSeen = prefs[Keys.SEEN_QUESTION_IDS] ?: emptySet()
            val currentWrong = prefs[Keys.WRONG_QUESTION_IDS] ?: emptySet()
            // Cap seen set lightly only if huge (e.g. > 5000) to keep DataStore compact
            val updatedSeen = (currentSeen + correctIds + wrongIds)
            val updatedWrong = (currentWrong - correctIds) + wrongIds
            prefs[Keys.SEEN_QUESTION_IDS] = updatedSeen
            prefs[Keys.WRONG_QUESTION_IDS] = updatedWrong
        }
    }

    suspend fun clearQuestionTracking() {
        context.tocflPrefsDataStore.edit { prefs ->
            prefs.remove(Keys.SEEN_QUESTION_IDS)
            prefs.remove(Keys.WRONG_QUESTION_IDS)
        }
    }
}
