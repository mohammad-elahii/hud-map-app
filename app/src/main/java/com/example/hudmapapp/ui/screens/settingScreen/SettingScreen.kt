package com.example.hudmapapp.ui.screens.settingScreen

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.hudmapapp.BuildConfig
import com.example.hudmapapp.data.model.HudSettings
import com.example.hudmapapp.ui.theme.components.HudButton
import com.example.hudmapapp.ui.theme.components.HudCard
import com.example.hudmapapp.ui.theme.components.HudDivider
import com.example.hudmapapp.ui.theme.components.HudSection
import com.example.hudmapapp.ui.theme.components.HudTopBar

/**
 * Configures persisted HUD display preferences and provides quick access to system location/permission settings.
 */
@Composable
fun SettingsScreen(
    navController: NavController,
    settings: HudSettings = HudSettings(),
    onDefaultMirrorModeChange: (Boolean) -> Unit = {},
    onMaxBrightnessChange: (Boolean) -> Unit = {},
    onKeepScreenOnChange: (Boolean) -> Unit = {},
    onResetDefaults: () -> Unit = {}
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        HudTopBar(
            title = "Settings",
            navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
            navigationContentDescription = "Back",
            onNavigationClick = { navController.popBackStack() }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HudSection(
                title = "HUD Display",
                subtitle = "Control how guidance is projected onto the windshield."
            ) {
                HudCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SettingToggleRow(
                            title = "Mirror mode by default",
                            description = "Start HUD sessions horizontally flipped for windshield reflection.",
                            checked = settings.defaultMirrorMode,
                            onCheckedChange = onDefaultMirrorModeChange
                        )

                        HudDivider(modifier = Modifier.padding(vertical = 12.dp))

                        SettingToggleRow(
                            title = "Maximum brightness in HUD",
                            description = "Boost screen brightness to 100% while HUD mode is active.",
                            checked = settings.maxBrightnessInHud,
                            onCheckedChange = onMaxBrightnessChange
                        )

                        HudDivider(modifier = Modifier.padding(vertical = 12.dp))

                        SettingToggleRow(
                            title = "Keep screen awake in HUD",
                            description = "Prevent the display from sleeping during active HUD navigation.",
                            checked = settings.keepScreenOnInHud,
                            onCheckedChange = onKeepScreenOnChange
                        )
                    }
                }
            }

            HudSection(
                title = "Permissions & System",
                subtitle = "Manage Android location services and app permissions."
            ) {
                HudCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HudButton(
                            text = "App Permissions",
                            leadingIcon = Icons.Filled.Security,
                            onClick = {
                                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                    data = Uri.fromParts("package", context.packageName, null)
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }
                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        HudButton(
                            text = "Location Services",
                            leadingIcon = Icons.Filled.LocationOn,
                            onClick = {
                                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS).apply {
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }
                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            HudSection(
                title = "About"
            ) {
                HudCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Version",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        HudDivider()

                        HudButton(
                            text = "Reset to Defaults",
                            leadingIcon = Icons.Filled.RestartAlt,
                            onClick = onResetDefaults,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
