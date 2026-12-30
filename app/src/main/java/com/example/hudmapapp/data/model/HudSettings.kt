package com.example.hudmapapp.data.model

/**
 * User-configurable preferences for HUD projection mode.
 */
data class HudSettings(
    val defaultMirrorMode: Boolean = false,
    val maxBrightnessInHud: Boolean = true,
    val keepScreenOnInHud: Boolean = true
)
