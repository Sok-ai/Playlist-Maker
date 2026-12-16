package com.example.playlistmaker.settings.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.settings.ui.components.SettingItem
import com.example.playlistmaker.settings.ui.components.SettingSwitch

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier, isDarkTheme: Boolean,
    onBackClick: () -> Unit,
    onChangeTheme: (Boolean) -> Unit,
    onShareClick: () -> Unit,
    onSupportClick: () -> Unit,
    onUserAgreementClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = onBackClick,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_settings_back_arrow),
                        contentDescription = "",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = stringResource(id = R.string.settings_name_page),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            SettingSwitch(
                itemText = stringResource(R.string.settings_text_theme),
                checked = isDarkTheme,
                onCheckedChange = { newTheme ->
                    onChangeTheme(newTheme)
                }
            )

            SettingItem(
                itemText = stringResource(R.string.settings_text_share),
                painter = painterResource(R.drawable.ic_settings_share),
                onClick = onShareClick
            )
            SettingItem(
                itemText = stringResource(R.string.settings_text_support),
                painter = painterResource(R.drawable.ic_settings_support),
                onClick = onSupportClick
            )
            SettingItem(
                itemText = stringResource(R.string.settings_text_user_agreement),
                painter = painterResource(R.drawable.ic_settings_arrow_forward),
                onClick = onUserAgreementClick
            )
        }
    }
}

@PreviewLightDark
@Composable
fun SettingsScreenPreview() {
    PlaylistMakerTheme {
        SettingsScreen(
            onBackClick = {},
            isDarkTheme = false,
            onChangeTheme = {},
            onShareClick = {},
            onSupportClick = {},
            onUserAgreementClick = {}
        )
    }
}