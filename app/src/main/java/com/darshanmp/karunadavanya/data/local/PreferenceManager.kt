package com.darshanmp.karunadavanya.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

@Singleton
class PreferenceManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    private val DAILY_INSIGHT = stringPreferencesKey("daily_insight")
    private val DAILY_INSIGHT_DATE = stringPreferencesKey("daily_insight_date")
    private val APP_LANGUAGE = stringPreferencesKey("app_language")
    private val API_KEY = stringPreferencesKey("api_key")

    val isOnboardingCompleted: Flow<Boolean> = context.dataStore.data.map { it[ONBOARDING_COMPLETED] ?: false }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { it[ONBOARDING_COMPLETED] = completed }
    }

    val appLanguage: Flow<String> = context.dataStore.data.map { it[APP_LANGUAGE] ?: "en" }

    suspend fun setLanguage(languageCode: String) {
        context.dataStore.edit { it[APP_LANGUAGE] = languageCode }
    }

    val apiKey: Flow<String> = context.dataStore.data.map { it[API_KEY] ?: "" }

    suspend fun setApiKey(key: String) {
        context.dataStore.edit { it[API_KEY] = key }
    }

    val dailyInsight: Flow<String?> = context.dataStore.data.map { it[DAILY_INSIGHT] }
    val dailyInsightDate: Flow<String?> = context.dataStore.data.map { it[DAILY_INSIGHT_DATE] }

    suspend fun saveDailyInsight(insight: String, date: String) {
        context.dataStore.edit {
            it[DAILY_INSIGHT] = insight
            it[DAILY_INSIGHT_DATE] = date
        }
    }

    private val USER_TALUK = stringPreferencesKey("user_taluk")
    private val USER_UID = stringPreferencesKey("user_uid")
    private val USER_DISPLAY_NAME = stringPreferencesKey("user_display_name")

    val userTaluk: Flow<String> = context.dataStore.data.map { it[USER_TALUK] ?: "All Karnataka" }

    suspend fun setUserTaluk(taluk: String) {
        context.dataStore.edit { it[USER_TALUK] = taluk }
    }

    val userUid: Flow<String> = context.dataStore.data.map { 
        it[USER_UID] ?: "guest_${android.os.Build.ID}" 
    }

    suspend fun setUserUid(uid: String) {
        context.dataStore.edit { it[USER_UID] = uid }
    }

    val userDisplayName: Flow<String> = context.dataStore.data.map { it[USER_DISPLAY_NAME] ?: "Guest User" }

    suspend fun setUserDisplayName(name: String) {
        context.dataStore.edit { it[USER_DISPLAY_NAME] = name }
    }

    /**
     * Clears user session data on logout.
     * Preserves app settings (language, onboarding, api key).
     */
    suspend fun clearUserSession() {
        context.dataStore.edit {
            it.remove(USER_UID)
            it.remove(USER_DISPLAY_NAME)
        }
    }
}
