package com.darshanmp.karunadavanya.util

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "rate_limit_prefs")

@Singleton
class RateLimiter @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val ALERT_TIMESTAMPS = stringSetPreferencesKey("alert_timestamps")

    suspend fun canPostAlert(): Boolean {
        val now = System.currentTimeMillis()
        val oneHourAgo = now - (60 * 60 * 1000)
        
        val timestamps = context.dataStore.data.map { prefs ->
            prefs[ALERT_TIMESTAMPS] ?: emptySet()
        }.first().map { it.toLong() }.filter { it > oneHourAgo }

        return timestamps.size < Constants.MAX_ALERTS_PER_HOUR
    }

    suspend fun recordAlert() {
        val now = System.currentTimeMillis()
        context.dataStore.edit { prefs ->
            val current = prefs[ALERT_TIMESTAMPS] ?: emptySet()
            val updated = current.toMutableSet()
            updated.add(now.toString())
            prefs[ALERT_TIMESTAMPS] = updated
        }
    }
}
