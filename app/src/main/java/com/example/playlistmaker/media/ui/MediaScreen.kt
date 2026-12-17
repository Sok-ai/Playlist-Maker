package com.example.playlistmaker.media.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Playlist
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import kotlinx.coroutines.launch

@Composable
fun MediaScreen(
    modifier: Modifier = Modifier,
    initialPage: Int = 0,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    favoriteList: List<Song>,
    onFavoriteItemClick: (Song) -> Unit,
    playlistList: List<Playlist>,
    onPlaylistItemClick: (Playlist) -> Unit,
    onCreatePlaylistClick: () -> Unit
) {
    val titleRes = listOf(R.string.media_name_tag_favorites, R.string.media_name_tag_playlists)
    val pagerState = rememberPagerState(pageCount = { titleRes.size }, initialPage = initialPage)
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier
            .fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text(
                modifier = Modifier.padding(top = 14.dp, start = 16.dp, bottom = 16.dp),
                text = stringResource(id = R.string.media_name_page),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            SecondaryTabRow(
                selectedTabIndex = pagerState.currentPage,
                indicator = {
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier
                            .tabIndicatorOffset(pagerState.currentPage)
                            .padding(horizontal = 16.dp),
                        height = 2.dp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            ) {
                titleRes.forEachIndexed { index, value ->
                    Tab(
                        selectedContentColor = MaterialTheme.colorScheme.onSurface,
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        text = {
                            Text(text = stringResource(id = value))
                        },
                    )
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                when (page) {
                    0 -> FavoriteTabScreen(
                        songs = favoriteList,
                        onSongClick = onFavoriteItemClick
                    )

                    1 -> PlaylistTabScreen(
                        playlists = playlistList,
                        onPlaylistClick = onPlaylistItemClick,
                        onCreatePlaylistClick = onCreatePlaylistClick
                    )
                }
            }
        }
    }
}

@Preview(name = "Light", group = "Tab 1", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark", group = "Tab 1", uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class Tab1


@Preview(name = "Light", group = "Tab 2", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark", group = "Tab 2", uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class Tab2


@Composable
@Tab1
fun MediaScreenEmptyFavoritePreview() {
    PlaylistMakerTheme {
        MediaScreen(
            favoriteList = listOf(),
            onFavoriteItemClick = {},
            playlistList = listOf(),
            onPlaylistItemClick = {},
            onCreatePlaylistClick = {}
        )
    }
}

@Composable
@Tab1
fun MediaScreenFavoritePreview() {
    PlaylistMakerTheme {
        MediaScreen(
            favoriteList = listOf(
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
            onFavoriteItemClick = {},
            playlistList = listOf(),
            onPlaylistItemClick = {},
            onCreatePlaylistClick = {}
        )
    }
}

@Composable
@Tab2
fun MediaScreenEmptyPlaylistPreview() {
    PlaylistMakerTheme {
        MediaScreen(
            initialPage = 1,
            favoriteList = listOf(),
            onFavoriteItemClick = {},
            playlistList = listOf(),
            onPlaylistItemClick = {},
            onCreatePlaylistClick = {}
        )
    }
}

@Composable
@Tab2
fun MediaScreenPlaylistPreview() {
    PlaylistMakerTheme {
        MediaScreen(
            initialPage = 1,
            favoriteList = listOf(),
            onFavoriteItemClick = {},
            playlistList = listOf(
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
            onPlaylistItemClick = {},
            onCreatePlaylistClick = {}
        )
    }
}