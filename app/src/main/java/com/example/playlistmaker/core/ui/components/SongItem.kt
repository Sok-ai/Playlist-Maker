package com.example.playlistmaker.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.utils.TimeFormatter

@Composable
fun SongItem(modifier: Modifier = Modifier, song: Song, onSongClick: (Song) -> Unit) {
    val placeholderPainter = painterResource(id = R.drawable.ic_placeholder_45)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = { onSongClick(song) })
            .padding(vertical = 8.dp, horizontal = 13.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier.size(45.dp),
            model = song.artworkUrl100.ifBlank { null },
            placeholder = placeholderPainter,
            error = placeholderPainter,
            fallback = placeholderPainter,
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Spacer(Modifier.width(8.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = song.trackName,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = song.artistName,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelSmall
                )
                Icon(
                    painter = painterResource(R.drawable.ic_point),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = TimeFormatter.format(song.trackTimeMillis),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
        Icon(
            painter = painterResource(R.drawable.ic_settings_arrow_forward),
            contentDescription = "",
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@PreviewLightDark
@Composable
fun SongItemPreview() {
    PlaylistMakerTheme {
        SongItem(
            song = Song(
                trackId = 1,
                trackName = "Yesterday (Remastered 2009)",
                artistName = "The Beatles",
                primaryGenreName = "",
                country = "",
                trackTimeMillis = 65_000L,
                artworkUrl100 = "",
                previewUrl = ""
            ),
            onSongClick = {}
        )
    }
}