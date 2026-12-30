package com.edupath.app.data.local.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class PreferencesDataStore(context: Context) {
    private val dataStore = context.applicationContext.dataStore
    private val themeKey = intPreferencesKey("theme_mode")
    private val languageKey = stringPreferencesKey("language_tag")

    val preferences: Flow<UserPreferences> = dataStore.data.map {
        UserPreferences(
            darkThemeMode = it[themeKey] ?: ThemeMode.SYSTEM,
            languageTag = it[languageKey] ?: "en",
        )
    }

    suspend fun setThemeMode(mode: Int) {
        dataStore.edit { it[themeKey] = mode }
    }

    suspend fun setLanguage(tag: String) {
        dataStore.edit { it[languageKey] = tag }
    }
}
