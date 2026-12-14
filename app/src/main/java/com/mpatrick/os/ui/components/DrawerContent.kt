@file:OptIn(ExperimentalMaterial3Api::class)

package com.mpatrick.os.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.mpatrick.os.ui.AppScreen
import com.mpatrick.os.ui.i18n.tr
import com.mpatrick.os.ui.theme.MPatrickColors

@Composable
fun DrawerContent(
    selected: AppScreen,
    onAssistant: () -> Unit,
    onNewChat: () -> Unit,
    onSettings: () -> Unit
) {
    ModalDrawerSheet(drawerContainerColor = MPatrickColors.Surface) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
            PatrickAvatar(avatarSize = 64.dp)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Patrick AI",
                style = MaterialTheme.typography.titleLarge,
                color = MPatrickColors.Cyan
            )
            Text(
                text = "M-PATRICK OS",
                style = MaterialTheme.typography.bodyMedium,
                color = MPatrickColors.Muted
            )
        }
        HorizontalDivider(color = MPatrickColors.Outline)
        Spacer(Modifier.height(8.dp))
        DrawerItem(
            label = tr("المحادثة", "Assistant"),
            icon = Icons.Filled.Home,
            selected = selected == AppScreen.ASSISTANT,
            onClick = onAssistant
        )
        DrawerItem(
            label = tr("محادثة جديدة", "New conversation"),
            icon = Icons.Filled.Add,
            selected = false,
            onClick = onNewChat
        )
        DrawerItem(
            label = tr("الإعدادات", "Settings"),
            icon = Icons.Filled.Settings,
            selected = selected == AppScreen.SETTINGS,
            onClick = onSettings
        )
    }
}

@Composable
private fun DrawerItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = { Text(label) },
        selected = selected,
        onClick = onClick,
        icon = { Icon(icon, contentDescription = null) },
        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = MPatrickColors.SurfaceVariant,
            selectedTextColor = MPatrickColors.Cyan,
            selectedIconColor = MPatrickColors.Cyan,
            unselectedTextColor = MPatrickColors.OnBackground,
            unselectedIconColor = MPatrickColors.Muted
        )
    )
}
