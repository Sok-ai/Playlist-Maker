package com.example.playlistmaker.media.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.core.domain.model.Playlist
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun PlaylistGrid(
    modifier: Modifier = Modifier,
    playlists: List<Playlist>,
    onPlaylistClick: (Playlist) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = playlists,
            key = { playlist -> playlist.id }
        ) { playlist ->
            PlaylistItem(playlist = playlist, onPlaylistClick = onPlaylistClick)
        }
    }
}

@Composable
@PreviewLightDark
fun PlaylistGridPreview() {
    PlaylistMakerTheme {
        PlaylistGrid(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface),
            playlists = listOf(
                Playlist(
                    id = 0,
                    name = "BeSt SoNg EvEr!",
                    description = "",
                    pathImage = null,
                    songCount = 1
                ),
                Playlist(
                    id = 1,
                    name = "Best songs 2026",
                    description = "Best songs 2026 in the world",
                    pathImage = null,
                    songCount = 98
                ),
                Playlist(
                    id = 2,
                    name = "Summer Party",
                    description = "",
                    pathImage = null,
                    songCount = 157
                ),
            ),
            onPlaylistClick = {}
        )
    }
}

