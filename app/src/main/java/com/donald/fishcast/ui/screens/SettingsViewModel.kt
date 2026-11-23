package com.donald.fishcast.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.donald.fishcast.data.local.AppThemeMode
import com.donald.fishcast.data.local.UserPreferencesManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SettingsViewModel(
    private val preferencesManager: UserPreferencesManager
) : ViewModel() {

    val currentLanguage: StateFlow<String> = preferencesManager.languageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, preferencesManager.getLanguage())

    val currentThemeMode: StateFlow<AppThemeMode> = preferencesManager.themeFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, preferencesManager.getThemeMode())

    fun setLanguage(lang: String) {
        preferencesManager.setLanguage(lang)
    }

    fun setThemeMode(mode: AppThemeMode) {
        preferencesManager.setThemeMode(mode)
    }
}
