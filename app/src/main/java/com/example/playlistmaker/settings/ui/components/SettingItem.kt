package com.example.playlistmaker.settings.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.GRAY_YP

@Composable
fun SettingItem(
    modifier: Modifier = Modifier,
    itemText: String,
    painter: Painter,
    imageDescription: String = ""
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 21.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = itemText,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
        )
        Icon(
            painter = painter,
            contentDescription = imageDescription,
            tint = GRAY_YP
        )
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun SettingItemPreview() {
    SettingItem(
        itemText = "Поделиться приложением",
        painter = painterResource(R.drawable.ic_settings_share)
    )
}