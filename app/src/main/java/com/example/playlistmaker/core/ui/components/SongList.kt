package com.example.playlistmaker.core.ui.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme

@Composable
fun SongList(modifier: Modifier = Modifier, songs: List<Song>, onSongClick: (Song) -> Unit) {
    LazyColumn(modifier = modifier) {
        items(items = songs, key = { song -> song.trackId }) { song ->
            SongItem(song = song, onSongClick = onSongClick)
        }
    }
}

@Composable
@PreviewLightDark
fun SongListPreview() {
    PlaylistMakerTheme {
        SongList(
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
            ), onSongClick = {})
    }
}