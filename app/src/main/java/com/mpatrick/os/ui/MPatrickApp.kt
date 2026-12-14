@file:OptIn(ExperimentalMaterial3Api::class)

package com.mpatrick.os.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.mpatrick.os.ui.components.DrawerContent
import com.mpatrick.os.ui.i18n.LocalAppLanguage
import com.mpatrick.os.ui.i18n.tr
import com.mpatrick.os.ui.screens.AssistantScreen
import com.mpatrick.os.ui.screens.SettingsScreen
import com.mpatrick.os.ui.theme.MPatrickColors
import kotlinx.coroutines.launch

enum class AppScreen { ASSISTANT, SETTINGS }

@Composable
fun MPatrickApp(viewModel: AssistantViewModel) {
    val state by viewModel.uiState.collectAsState()
    val language = state.settings.language
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var screen by rememberSaveable { mutableStateOf(AppScreen.ASSISTANT) }

    fun go(target: AppScreen) {
        screen = target
        scope.launch { drawerState.close() }
    }

    CompositionLocalProvider(
        LocalAppLanguage provides language,
        LocalLayoutDirection provides if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        BackHandler(enabled = screen == AppScreen.SETTINGS) {
            screen = AppScreen.ASSISTANT
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                DrawerContent(
                    selected = screen,
                    onAssistant = { go(AppScreen.ASSISTANT) },
                    onNewChat = {
                        viewModel.clearChat()
                        go(AppScreen.ASSISTANT)
                    },
                    onSettings = { go(AppScreen.SETTINGS) }
                )
            }
        ) {
            Scaffold(
                containerColor = MPatrickColors.Background,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                if (screen == AppScreen.ASSISTANT) "M-PATRICK OS"
                                else tr("الإعدادات", "Settings")
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MPatrickColors.Surface,
                            titleContentColor = MPatrickColors.OnBackground,
                            navigationIconContentColor = MPatrickColors.Cyan
                        ),
                        navigationIcon = {
                            if (screen == AppScreen.SETTINGS) {
                                IconButton(onClick = { screen = AppScreen.ASSISTANT }) {
                                    Icon(Icons.Filled.ArrowBack, contentDescription = tr("رجوع", "Back"))
                                }
                            } else {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(Icons.Filled.Menu, contentDescription = tr("القائمة", "Menu"))
                                }
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    when (screen) {
                        AppScreen.ASSISTANT -> AssistantScreen(
                            state = state,
                            onSend = viewModel::sendMessage
                        )
                        AppScreen.SETTINGS -> SettingsScreen(
                            settings = state.settings,
                            onUpdate = viewModel::updateSettings
                        )
                    }
                }
            }
        }
    }
}
