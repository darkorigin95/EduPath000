package com.edupath.app.data.local.preferences

data class UserPreferences(
    val darkThemeMode: Int = ThemeMode.SYSTEM,
    val languageTag: String = "en",
)

object ThemeMode {
    const val SYSTEM = 0
    const val LIGHT = 1
    const val DARK = 2
}
