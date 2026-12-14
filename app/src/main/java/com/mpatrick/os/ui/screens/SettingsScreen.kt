package com.mpatrick.os.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mpatrick.os.data.AppSettings
import com.mpatrick.os.domain.AppLanguage
import com.mpatrick.os.ui.i18n.tr
import com.mpatrick.os.ui.theme.MPatrickColors

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onUpdate: (AppSettings) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        SectionTitle(tr("اللغة", "Language"))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AppLanguage.values().forEach { language ->
                FilterChip(
                    selected = settings.language == language,
                    onClick = { onUpdate(settings.copy(language = language)) },
                    label = { Text(if (language == AppLanguage.ARABIC) "العربية" else "English") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MPatrickColors.Blue,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        SectionTitle(tr("المحادثة", "Conversation"))
        SettingSwitch(
            title = tr("إظهار وقت الرسائل", "Show message times"),
            checked = settings.showTimestamps,
            onCheckedChange = { onUpdate(settings.copy(showTimestamps = it)) }
        )
        SettingSwitch(
            title = tr("تأثيرات التوهج", "Glow effects"),
            checked = settings.glowEffects,
            onCheckedChange = { onUpdate(settings.copy(glowEffects = it)) }
        )

        Spacer(Modifier.height(24.dp))
        SectionTitle(tr("حول التطبيق", "About"))
        Text(
            text = "M-PATRICK OS 1.0.0",
            style = MaterialTheme.typography.bodyLarge,
            color = MPatrickColors.OnBackground
        )
        Text(
            text = tr("Patrick AI — النواة المحلية v1", "Patrick AI — local core v1"),
            style = MaterialTheme.typography.bodyMedium,
            color = MPatrickColors.Muted
        )
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MPatrickColors.Cyan,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
private fun SettingSwitch(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = MPatrickColors.OnBackground,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedTrackColor = MPatrickColors.Blue,
                checkedThumbColor = Color.White
            )
        )
    }
}
