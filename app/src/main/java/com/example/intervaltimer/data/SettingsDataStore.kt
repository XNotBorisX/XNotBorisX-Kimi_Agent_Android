package com.example.intervaltimer.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "timer_settings")

class SettingsDataStore(private val context: Context) {
    
    companion object {
        val INTERVAL_1_KEY = intPreferencesKey("interval_1_seconds")
        val INTERVAL_2_KEY = intPreferencesKey("interval_2_seconds")
        val CYCLE_COUNT_KEY = intPreferencesKey("cycle_count")
    }
    
    val settingsFlow: Flow<TimerSettings> = context.dataStore.data.map { preferences ->
        TimerSettings(
            interval1Seconds = preferences[INTERVAL_1_KEY] ?: TimerSettings.DEFAULT.interval1Seconds,
            interval2Seconds = preferences[INTERVAL_2_KEY] ?: TimerSettings.DEFAULT.interval2Seconds,
            cycleCount = preferences[CYCLE_COUNT_KEY] ?: TimerSettings.DEFAULT.cycleCount
        )
    }
    
    suspend fun saveSettings(settings: TimerSettings) {
        context.dataStore.edit { preferences ->
            preferences[INTERVAL_1_KEY] = settings.interval1Seconds
            preferences[INTERVAL_2_KEY] = settings.interval2Seconds
            preferences[CYCLE_COUNT_KEY] = settings.cycleCount
        }
    }
    
    suspend fun clearSettings() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
