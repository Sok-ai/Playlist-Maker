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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.ysDisplayFamily
import com.example.playlistmaker.settings.ui.components.SettingItem
import com.example.playlistmaker.settings.ui.components.SettingSwitch

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var checkedTheme by rememberSaveable { mutableStateOf(false) }
    val scheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(scheme.background)
            .padding(top = 16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            IconButton(
                onClick = {

                },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_settings_back_arrow),
                    contentDescription = ""
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(id = R.string.settings_name_page),
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = ysDisplayFamily,
            )
        }
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
        ) {

            SettingSwitch(
                itemText = stringResource(R.string.settings_text_theme),
                checked = checkedTheme,
                onCheckedChange = { newState ->
                    checkedTheme = newState
                }
            )

            SettingItem(
                itemText = stringResource(R.string.settings_text_share),
                painter = painterResource(R.drawable.ic_settings_share)
            )
            SettingItem(
                itemText = stringResource(R.string.settings_text_support),
                painter = painterResource(R.drawable.ic_settings_support)
            )
            SettingItem(
                itemText = stringResource(R.string.settings_text_user_agreement),
                painter = painterResource(R.drawable.ic_settings_arrow_forward)
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}