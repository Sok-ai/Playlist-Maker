package com.example.playlistmaker.settings.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.core.ui.theme.BLUE_YP
import com.example.playlistmaker.core.ui.theme.GRAY_YP
import com.example.playlistmaker.core.ui.theme.LIGHT_BLUE_YP
import com.example.playlistmaker.core.ui.theme.LIGHT_GRAY_YP

@Composable
fun SettingSwitch(
    modifier: Modifier = Modifier,
    itemText: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 21.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = itemText,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
        )
        Switch(
            checked = checked,
            onCheckedChange = {
                onCheckedChange(it)
            },
            colors = SwitchDefaults.colors(
                uncheckedThumbColor = GRAY_YP,
                checkedThumbColor = BLUE_YP,
                checkedTrackColor = LIGHT_BLUE_YP,
                uncheckedTrackColor = LIGHT_GRAY_YP,
                uncheckedBorderColor = Color.Transparent,
                checkedBorderColor = Color.Transparent
            )
        )
    }
}

@Composable
@Preview(showBackground = true)
fun SettingSwitchPreview() {
    SettingSwitch(
        itemText = "Темная тема",
        checked = false,
        onCheckedChange = {}
    )
}