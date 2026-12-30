package com.example.hudmapapp.data.repository

import android.content.Context
import com.example.hudmapapp.data.model.HudSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Minimal key-value abstraction so [HudSettingsRepository] can be unit-tested without Android framework dependencies.
 */
interface HudSettingsStore {
    fun getBoolean(key: String, defaultValue: Boolean): Boolean
    fun putBoolean(key: String, value: Boolean)
}

class SharedPreferencesHudSettingsStore(
    context: Context,
    prefsName: String = DEFAULT_PREFS_NAME
) : HudSettingsStore {
    private val prefs = context.applicationContext.getSharedPreferences(prefsName, Context.MODE_PRIVATE)

    override fun getBoolean(key: String, defaultValue: Boolean): Boolean =
        prefs.getBoolean(key, defaultValue)

    override fun putBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    companion object {
        const val DEFAULT_PREFS_NAME = "hud_map_settings"
    }
}

/**
 * Persists and exposes [HudSettings] as an observable [StateFlow].
 */
class HudSettingsRepository(
    private val store: HudSettingsStore
) {
    private val _settings = MutableStateFlow(readFromStore())
    val settings: StateFlow<HudSettings> = _settings.asStateFlow()

    fun setDefaultMirrorMode(enabled: Boolean) {
        store.putBoolean(KEY_DEFAULT_MIRROR_MODE, enabled)
        _settings.value = _settings.value.copy(defaultMirrorMode = enabled)
    }

    fun setMaxBrightnessInHud(enabled: Boolean) {
        store.putBoolean(KEY_MAX_BRIGHTNESS_IN_HUD, enabled)
        _settings.value = _settings.value.copy(maxBrightnessInHud = enabled)
    }

    fun setKeepScreenOnInHud(enabled: Boolean) {
        store.putBoolean(KEY_KEEP_SCREEN_ON_IN_HUD, enabled)
        _settings.value = _settings.value.copy(keepScreenOnInHud = enabled)
    }

    fun resetToDefaults() {
        val defaults = HudSettings()
        store.putBoolean(KEY_DEFAULT_MIRROR_MODE, defaults.defaultMirrorMode)
        store.putBoolean(KEY_MAX_BRIGHTNESS_IN_HUD, defaults.maxBrightnessInHud)
        store.putBoolean(KEY_KEEP_SCREEN_ON_IN_HUD, defaults.keepScreenOnInHud)
        _settings.value = defaults
    }

    private fun readFromStore(): HudSettings {
        val defaults = HudSettings()
        return HudSettings(
            defaultMirrorMode = store.getBoolean(KEY_DEFAULT_MIRROR_MODE, defaults.defaultMirrorMode),
            maxBrightnessInHud = store.getBoolean(KEY_MAX_BRIGHTNESS_IN_HUD, defaults.maxBrightnessInHud),
            keepScreenOnInHud = store.getBoolean(KEY_KEEP_SCREEN_ON_IN_HUD, defaults.keepScreenOnInHud)
        )
    }

    companion object {
        const val KEY_DEFAULT_MIRROR_MODE = "default_mirror_mode"
        const val KEY_MAX_BRIGHTNESS_IN_HUD = "max_brightness_in_hud"
        const val KEY_KEEP_SCREEN_ON_IN_HUD = "keep_screen_on_in_hud"

        fun create(context: Context): HudSettingsRepository =
            HudSettingsRepository(SharedPreferencesHudSettingsStore(context))
    }
}
