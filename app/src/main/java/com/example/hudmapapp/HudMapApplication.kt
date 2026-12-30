package com.example.hudmapapp

import android.app.Application
import com.example.hudmapapp.data.repository.HudSettingsRepository
import com.example.hudmapapp.location.FusedLocationUpdateSource
import com.example.hudmapapp.location.LocationProvider
import com.example.hudmapapp.location.SharedLocationProvider
import com.example.hudmapapp.navigation.NavigationManager
import com.google.android.libraries.navigation.NavigationApi

/**
 * Application entry point that initializes the Navigation SDK API key and wires
 * process-scoped singletons (location provider, navigation manager, and HUD settings).
 */
class HudMapApplication : Application() {

    lateinit var navigationManager: NavigationManager
        private set

    lateinit var locationProvider: LocationProvider
        private set

    lateinit var settingsRepository: HudSettingsRepository
        private set

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.MAPS_API_KEY.isNotBlank()) {
            NavigationApi.setApiKey(BuildConfig.MAPS_API_KEY)
        }
        settingsRepository = HudSettingsRepository.create(applicationContext)
        locationProvider = SharedLocationProvider(
            FusedLocationUpdateSource(applicationContext)
        )
        navigationManager = NavigationManager()

        navigationManager.initialize(this)
    }
}
