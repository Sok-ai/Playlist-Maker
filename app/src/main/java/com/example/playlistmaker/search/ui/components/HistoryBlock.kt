package com.example.playlistmaker.search.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.components.SongItem
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun HistoryBlock(
    modifier: Modifier = Modifier,
    songs: List<Song>,
    onSongClick: (Song) -> Unit,
    onClearClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.text_search_history),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(Modifier.height(20.dp))
        songs.forEach { song ->
            SongItem(
                song = song,
                onSongClick = onSongClick
            )
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onClearClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background
            )
        ) {
            Text(
                text = stringResource(R.string.btn_clear_search_history),
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

@PreviewLightDark
@Composable
fun HistoryBlockPreview() {
    PlaylistMakerTheme {
        HistoryBlock(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            songs = listOf(
                Song(
                    trackId = 1,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 2,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 3,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 4,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 5,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 6,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
                Song(
                    trackId = 7,
                    trackName = "Yesterday (Remastered 2009)",
                    artistName = "The Beatles",
                    primaryGenreName = "",
                    country = "",
                    trackTimeMillis = 65_000L,
                    artworkUrl100 = "",
                    previewUrl = ""
                ),
            ),
            onSongClick = {},
            onClearClick = {}
        )
    }
}