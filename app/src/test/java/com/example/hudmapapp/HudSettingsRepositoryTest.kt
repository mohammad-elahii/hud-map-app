package com.example.hudmapapp

import com.example.hudmapapp.data.model.HudSettings
import com.example.hudmapapp.data.repository.HudSettingsRepository
import com.example.hudmapapp.data.repository.HudSettingsStore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HudSettingsRepositoryTest {

    private class InMemorySettingsStore : HudSettingsStore {
        private val values = mutableMapOf<String, Boolean>()

        override fun getBoolean(key: String, defaultValue: Boolean): Boolean =
            values[key] ?: defaultValue

        override fun putBoolean(key: String, value: Boolean) {
            values[key] = value
        }
    }

    @Test
    fun defaultsMatchExpectedHudConfiguration() {
        val repository = HudSettingsRepository(InMemorySettingsStore())

        assertEquals(
            HudSettings(
                defaultMirrorMode = false,
                maxBrightnessInHud = true,
                keepScreenOnInHud = true
            ),
            repository.settings.value
        )
    }

    @Test
    fun updatesPersistAcrossRepositoryInstances() {
        val store = InMemorySettingsStore()
        val firstRepo = HudSettingsRepository(store)

        firstRepo.setDefaultMirrorMode(true)
        firstRepo.setMaxBrightnessInHud(false)
        firstRepo.setKeepScreenOnInHud(false)

        val reloadedRepo = HudSettingsRepository(store)
        assertTrue(reloadedRepo.settings.value.defaultMirrorMode)
        assertFalse(reloadedRepo.settings.value.maxBrightnessInHud)
        assertFalse(reloadedRepo.settings.value.keepScreenOnInHud)
    }

    @Test
    fun resetToDefaultsRestoresInitialValues() {
        val store = InMemorySettingsStore()
        val repository = HudSettingsRepository(store)

        repository.setDefaultMirrorMode(true)
        repository.setMaxBrightnessInHud(false)
        repository.setKeepScreenOnInHud(false)

        repository.resetToDefaults()

        assertEquals(HudSettings(), repository.settings.value)
        assertEquals(HudSettings(), HudSettingsRepository(store).settings.value)
    }
}
