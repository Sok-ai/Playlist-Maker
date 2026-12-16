package com.example.playlistmaker.media.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Playlist
import com.example.playlistmaker.core.ui.components.EmptyState
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.media.ui.components.PlaylistGrid

@Composable
fun PlaylistTabScreen(
    modifier: Modifier = Modifier,
    playlists: List<Playlist>,
    onPlaylistClick: (Playlist) -> Unit,
    onCreatePlaylistClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onCreatePlaylistClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background
            )
        ) {
            Text(
                text = stringResource(R.string.media_btn_text_playlists),
                style = MaterialTheme.typography.headlineMedium
            )
        }
        if (playlists.isEmpty()) {
            Spacer(Modifier.height(46.dp))
            EmptyState(
                text = stringResource(R.string.media_text_error_playlists),
                imageRes = R.drawable.ic_empty_song,
            )
        } else {
            Spacer(Modifier.height(16.dp))
            PlaylistGrid(playlists = playlists, onPlaylistClick = onPlaylistClick)
        }
    }
}

@Composable
@Preview(showBackground = true, name = "Empty")
fun PlaylistTabScreenEmptyPreview() {
    PlaylistMakerTheme {
        PlaylistTabScreen(
            playlists = listOf(),
            onPlaylistClick = {},
            onCreatePlaylistClick = {}
        )
    }
}

@Composable
@PreviewLightDark
fun PlaylistTabScreenPreview() {
    PlaylistMakerTheme {
        PlaylistTabScreen(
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
            onPlaylistClick = {},
            onCreatePlaylistClick = {}
        )
    }
}