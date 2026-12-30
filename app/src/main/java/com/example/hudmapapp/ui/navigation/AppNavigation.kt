package com.example.hudmapapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.activity.ComponentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hudmapapp.HudMapApplication
import com.example.hudmapapp.navigation.NavigationSessionCoordinator
import com.example.hudmapapp.ui.screens.hudScreen.HUDScreen
import com.example.hudmapapp.ui.screens.homeScreen.HomeScreen
import com.example.hudmapapp.ui.screens.introductionScreens.IntroductionScreen1
import com.example.hudmapapp.ui.screens.introductionScreens.IntroductionScreen2
import com.example.hudmapapp.ui.screens.introductionScreens.IntroductionScreen3
import com.example.hudmapapp.ui.screens.settingScreen.SettingsScreen
import com.example.hudmapapp.ui.screens.splashScreen.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current
    val application = context.applicationContext as HudMapApplication

    val sessionCoordinator: NavigationSessionCoordinator = viewModel(
        viewModelStoreOwner = context as ComponentActivity,
        factory = NavigationSessionCoordinator.Factory(application.navigationManager)
    )
    val sessionState by sessionCoordinator.sessionState.collectAsState()
    val navigationState by sessionCoordinator.navigationState.collectAsState()
    val hudSettings by application.settingsRepository.settings.collectAsState()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash
    ) {

        composable<AppRoute.Splash> {
            SplashScreen(
                navController = navController
            )
        }

        composable<AppRoute.Introduction1> {
            IntroductionScreen1(
                navController = navController
            )
        }

        composable<AppRoute.Introduction2> {
            IntroductionScreen2(
                navController = navController
            )
        }

        composable<AppRoute.Introduction3> {
            IntroductionScreen3(
                navController = navController
            )
        }

        composable<AppRoute.Home> {
            HomeScreen(
                navController = navController,
                locationProvider = application.locationProvider,
                sessionCoordinator = sessionCoordinator,
                onStartNavigation = { navController.navigate(AppRoute.HUD) }
            )
        }

        composable<AppRoute.HUD> {
            HUDScreen(
                navController = navController,
                sessionState = sessionState,
                navigationState = navigationState,
                hudSettings = hudSettings,
                onStop = { sessionCoordinator.stopNavigation() },
                onResume = { sessionCoordinator.resume() },
                onRetry = { sessionCoordinator.retryStart() }
            )
        }

        composable<AppRoute.Settings> {
            SettingsScreen(
                navController = navController,
                settings = hudSettings,
                onDefaultMirrorModeChange = application.settingsRepository::setDefaultMirrorMode,
                onMaxBrightnessChange = application.settingsRepository::setMaxBrightnessInHud,
                onKeepScreenOnChange = application.settingsRepository::setKeepScreenOnInHud,
                onResetDefaults = application.settingsRepository::resetToDefaults
            )
        }
    }
}
