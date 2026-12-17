package com.example.playlistmaker.media.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Playlist
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun PlaylistItem(
    modifier: Modifier = Modifier,
    playlist: Playlist,
    onPlaylistClick: (Playlist) -> Unit
) {
    val placeholderPainter = painterResource(id = R.drawable.ic_placeholder_45)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = { onPlaylistClick(playlist) })
    ) {
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(MaterialTheme.shapes.small),
            model = playlist.pathImage,
            placeholder = placeholderPainter,
            error = placeholderPainter,
            fallback = placeholderPainter,
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = playlist.name,
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = pluralStringResource(
                R.plurals.media_playlist_amount_songs,
                playlist.songCount,
                playlist.songCount
            ),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleSmall
        )
    }
}

@PreviewLightDark
@Composable
fun PlaylistItemPreview() {
    PlaylistMakerTheme {
        PlaylistItem(
            playlist = Playlist(
                id = 0,
                name = "Best songs 2026",
                description = "Best songs 2026 in the world",
                pathImage = null,
                songCount = 98
            ),
            onPlaylistClick = {}
        )
    }
}