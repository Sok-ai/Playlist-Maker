package com.example.playlistmaker.media.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.components.EmptyState
import com.example.playlistmaker.core.ui.components.SongList
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun FavoriteTabScreen(
    modifier: Modifier = Modifier,
    songs: List<Song>,
    onSongClick: (Song) -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (songs.isEmpty()) {
            Spacer(Modifier.height(106.dp))
            EmptyState(
                text = stringResource(R.string.media_text_error_favorites),
                imageRes = R.drawable.ic_empty_song,
            )
        } else {
            Spacer(Modifier.height(16.dp))
            SongList(songs = songs, onSongClick = onSongClick)
        }
    }
}

@Composable
@PreviewLightDark
fun FavoriteTabScreenEmptyPreview() {
    PlaylistMakerTheme {
        FavoriteTabScreen(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            songs = listOf(),
            onSongClick = {})
    }
}

@Composable
@PreviewLightDark
fun FavoriteTabScreenPreview() {
    PlaylistMakerTheme {
        FavoriteTabScreen(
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
            onSongClick = {})
    }
}