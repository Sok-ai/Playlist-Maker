package com.example.playlistmaker.settings.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.Dimens
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun SettingItem(
    modifier: Modifier = Modifier,
    itemText: String,
    painter: Painter,
    imageDescription: String = "",
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .clickable(onClick = {
                onClick()
            })
            .fillMaxWidth()
            .padding(
                vertical = Dimens.SettingItemVerticalPadding,
                horizontal = Dimens.ScreenHorizontalPadding
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = itemText,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Icon(
            painter = painter,
            contentDescription = imageDescription,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
@PreviewLightDark
fun SettingItemPreview() {
    PlaylistMakerTheme {
        SettingItem(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            itemText = "Поделиться приложением",
            painter = painterResource(R.drawable.ic_settings_share),
            onClick = {}
        )
    }
}