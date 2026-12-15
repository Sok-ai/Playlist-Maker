package com.example.playlistmaker.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.core.ui.theme.ysDisplayFamily

@Composable
fun EmptyState(
    text: String,
    imageRes: Int,
    imageDescription: String = "",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = imageDescription
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            modifier = Modifier.widthIn(max = 312.dp),
            text = text,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@PreviewLightDark
@Composable
fun EmptyStatePreview() {
    PlaylistMakerTheme() {
        EmptyState(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            imageRes = R.drawable.ic_empty_song,
            text = stringResource(R.string.media_text_error_playlists)
        )
    }
}