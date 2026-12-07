package com.junkfood.seal.ui.page.settings

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.EnergySavingsLeaf
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SettingsApplications
import androidx.compose.material.icons.rounded.SignalCellular4Bar
import androidx.compose.material.icons.rounded.SignalWifi4Bar
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.VideoFile
import androidx.compose.material.icons.rounded.ViewComfy
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.junkfood.seal.App
import com.junkfood.seal.R
import com.junkfood.seal.ui.common.Route
import com.junkfood.seal.ui.common.intState
import com.junkfood.seal.ui.component.PreferencesHintCard
import com.junkfood.seal.ui.ios.IosCard
import com.junkfood.seal.ui.ios.IosLargeNavBar
import com.junkfood.seal.ui.ios.IosRow
import com.junkfood.seal.ui.ios.IosSectionHeader
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType
import com.junkfood.seal.util.EXTRACT_AUDIO
import com.junkfood.seal.util.PreferenceUtil.getBoolean
import com.junkfood.seal.util.PreferenceUtil.updateInt
import com.junkfood.seal.util.SHOW_SPONSOR_MSG

@SuppressLint("BatteryLife")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsPage(onNavigateBack: () -> Unit, onNavigateTo: (String) -> Unit) {
    val context = LocalContext.current
    val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
    var showBatteryHint by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                !pm.isIgnoringBatteryOptimizations(context.packageName)
            } else {
                false
            }
        )
    }
    val intent =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                data = Uri.parse("package:${context.packageName}")
            }
        } else {
            Intent()
        }
    val isActivityAvailable: Boolean =
        if (Build.VERSION.SDK_INT < 23) false
        else if (Build.VERSION.SDK_INT < 33)
            context.packageManager
                .queryIntentActivities(intent, PackageManager.MATCH_ALL)
                .isNotEmpty()
        else
            context.packageManager
                .queryIntentActivities(
                    intent,
                    PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_SYSTEM_ONLY.toLong()),
                )
                .isNotEmpty()

    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                showBatteryHint = !pm.isIgnoringBatteryOptimizations(context.packageName)
            }
        }
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val colors = IosTheme.colors

    val showSponsorMessage by SHOW_SPONSOR_MSG.intState

    LaunchedEffect(Unit) { SHOW_SPONSOR_MSG.updateInt(showSponsorMessage + 1) }

    Scaffold(
        modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        topBar = {
            IosLargeNavBar(
                title = stringResource(id = R.string.settings),
                onBack = { onNavigateBack() },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 40.dp),
        ) {
            item {
                AppIdentityCard()
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                item {
                    AnimatedVisibility(
                        visible = showBatteryHint && isActivityAvailable,
                        exit = shrinkVertically() + fadeOut(),
                    ) {
                        PreferencesHintCard(
                            title = stringResource(R.string.battery_configuration),
                            icon = Icons.Rounded.EnergySavingsLeaf,
                            description = stringResource(R.string.battery_configuration_desc),
                        ) {
                            launcher.launch(intent)
                            showBatteryHint =
                                !pm.isIgnoringBatteryOptimizations(context.packageName)
                        }
                    }
                }
            }
            if (!showBatteryHint && showSponsorMessage > 30)
                item {
                    PreferencesHintCard(
                        title = stringResource(id = R.string.sponsor),
                        icon = Icons.Rounded.VolunteerActivism,
                        description = stringResource(id = R.string.sponsor_desc),
                    ) {
                        onNavigateTo(Route.DONATE)
                    }
                }

            item { IosSectionHeader(stringResource(R.string.download_settings_desc)) }
            item {
                SettingsGroup {
                    IosRow(
                        title = stringResource(id = R.string.general_settings),
                        subtitle = stringResource(id = R.string.general_settings_desc),
                        icon = Icons.Rounded.SettingsApplications,
                        iconTint = colors.gray,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.GENERAL_DOWNLOAD_PREFERENCES) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.download_directory),
                        subtitle = stringResource(id = R.string.download_directory_desc),
                        icon = Icons.Rounded.Folder,
                        iconTint = colors.blue,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.DOWNLOAD_DIRECTORY) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.format),
                        subtitle = stringResource(id = R.string.format_settings_desc),
                        icon =
                            if (EXTRACT_AUDIO.getBoolean()) Icons.Rounded.AudioFile
                            else Icons.Rounded.VideoFile,
                        iconTint = colors.orange,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.DOWNLOAD_FORMAT) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.network),
                        subtitle = stringResource(id = R.string.network_settings_desc),
                        icon =
                            if (App.connectivityManager.isActiveNetworkMetered)
                                Icons.Rounded.SignalCellular4Bar
                            else Icons.Rounded.SignalWifi4Bar,
                        iconTint = colors.green,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.NETWORK_PREFERENCES) },
                    )
                }
            }

            item { IosSectionHeader(stringResource(R.string.interface_and_interaction)) }
            item {
                SettingsGroup {
                    IosRow(
                        title = stringResource(id = R.string.custom_command),
                        subtitle = stringResource(id = R.string.custom_command_desc),
                        icon = Icons.Rounded.Terminal,
                        iconTint = colors.indigo,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.TEMPLATE) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.look_and_feel),
                        subtitle = stringResource(id = R.string.display_settings),
                        icon = Icons.Rounded.Palette,
                        iconTint = colors.pink,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.APPEARANCE) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.interface_and_interaction),
                        subtitle = stringResource(id = R.string.settings_before_download),
                        icon = Icons.Rounded.ViewComfy,
                        iconTint = colors.teal,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.INTERACTION) },
                    )
                }
            }

            item { IosSectionHeader(stringResource(R.string.about)) }
            item {
                SettingsGroup {
                    IosRow(
                        title = stringResource(R.string.trouble_shooting),
                        subtitle = stringResource(R.string.trouble_shooting_desc),
                        icon = Icons.Rounded.BugReport,
                        iconTint = colors.red,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.TROUBLESHOOTING) },
                    )
                    IosRow(
                        title = stringResource(id = R.string.about),
                        subtitle = stringResource(id = R.string.about_page),
                        icon = Icons.Rounded.Info,
                        iconTint = colors.blue,
                        showChevron = true,
                        minHeight = 56.dp,
                        onClick = { onNavigateTo(Route.ABOUT) },
                    )
                }
            }
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 8.dp),
                    horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = stringResource(id = R.string.app_name) + " · " + App.packageInfo.versionName,
                        style = IosType.Caption1,
                        color = colors.tertiaryLabel,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                    Text(
                        text = "com.dev.lumiria",
                        modifier = Modifier.padding(top = 2.dp),
                        style = IosType.Caption2,
                        color = colors.quaternaryLabel,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsGroup(content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit) {
    IosCard(
        modifier = Modifier.padding(horizontal = 16.dp),
        content = content,
    )
}

@Composable
private fun AppIdentityCard() {
    val colors = IosTheme.colors
    IosCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier =
                    Modifier.size(64.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color.Black),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Logo do lobo Lumìria",
                    modifier = Modifier.size(58.dp),
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = IosType.Title2,
                    color = colors.label,
                )
                Text(
                    text = "v${App.packageInfo.versionName}",
                    style = IosType.Footnote,
                    color = colors.secondaryLabel,
                )
            }
        }
    }
}
