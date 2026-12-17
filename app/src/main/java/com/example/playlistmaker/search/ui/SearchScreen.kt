package com.example.playlistmaker.search.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.core.ui.components.EmptyState
import com.example.playlistmaker.core.ui.components.LoadingState
import com.example.playlistmaker.core.ui.components.SongList
import com.example.playlistmaker.core.ui.theme.GRAY_YP
import com.example.playlistmaker.core.ui.theme.LIGHT_GRAY_YP
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.search.domain.model.SearchResult
import com.example.playlistmaker.search.ui.components.ErrorState
import com.example.playlistmaker.search.ui.components.HistoryBlock

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    searchState: SearchResult,
    query: String,
    onQueryChange: (String) -> Unit,
    historySongList: List<Song>,
    onHistorySongClick: (Song) -> Unit,
    onResultSongClick: (Song) -> Unit,
    onRefreshClick: () -> Unit,
    onClearHistoryClick: () -> Unit,
    onSearchImeSubmit: () -> Unit,
) {
    var isFocused by remember { mutableStateOf(false) }
    val isDark = isSystemInDarkTheme()
    val showHistory = isFocused && query.isEmpty() && historySongList.isNotEmpty()
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val fieldContainer = if (isDark) Color.White else LIGHT_GRAY_YP
    val fieldIcon = if (isDark) Color.Black else GRAY_YP
    val fieldText = Color.Black

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
        ) {
            Text(
                modifier = Modifier.padding(top = 14.dp, start = 16.dp),
                text = stringResource(id = R.string.search_name_page),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(24.dp))
            TextField(
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .onFocusChanged { isFocused = it.isFocused },
                value = query,
                onValueChange = onQueryChange,
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_hint)
                    )
                },
                leadingIcon = {
                    Icon(
                        painterResource(R.drawable.ic_search),
                        contentDescription = null
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = {
                            onQueryChange("")
                            focusManager.clearFocus()
                            keyboardController?.hide()
                        }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_clear_input),
                                "",
                                tint = fieldIcon
                            )
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                        onSearchImeSubmit()
                    }
                ),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = fieldContainer,
                    focusedContainerColor = fieldContainer,
                    unfocusedTextColor = fieldText,
                    focusedTextColor = fieldText,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    unfocusedPlaceholderColor = fieldIcon,
                    focusedPlaceholderColor = fieldIcon,
                    unfocusedLeadingIconColor = fieldIcon,
                    focusedLeadingIconColor = fieldIcon,
                    unfocusedTrailingIconColor = fieldIcon,
                    focusedTrailingIconColor = fieldIcon,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = MaterialTheme.shapes.medium
            )

            if (showHistory) {
                HistoryBlock(
                    modifier = Modifier.padding(top = 20.dp),
                    songs = historySongList,
                    onSongClick = onHistorySongClick,
                    onClearClick = onClearHistoryClick
                )
            } else {
                when (searchState) {
                    SearchResult.Empty -> {
                        Spacer(Modifier.height(110.dp))
                        EmptyState(
                            modifier = Modifier.fillMaxWidth(),
                            text = stringResource(R.string.search_empty),
                            imageRes = R.drawable.ic_empty_song
                        )
                    }

                    SearchResult.Error -> {
                        Spacer(Modifier.height(110.dp))
                        ErrorState(
                            modifier = Modifier.fillMaxWidth(),
                            imageRes = R.drawable.ic_network_error,
                            text = stringResource(R.string.network_error),
                            onRefreshState = onRefreshClick
                        )
                    }

                    SearchResult.Loading -> {
                        Spacer(Modifier.height(148.dp))
                        LoadingState(modifier = Modifier.fillMaxWidth())
                    }

                    is SearchResult.Success -> SongList(
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = 24.dp),
                        songs = searchState.songs,
                        onSongClick = onResultSongClick
                    )

                    SearchResult.Idle -> {}
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun SearchScreenPreview() {
    PlaylistMakerTheme {
        SearchScreen(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            searchState = SearchResult.Empty,
            query = "",
            onQueryChange = {},
            onResultSongClick = {},
            onHistorySongClick = {},
            historySongList = listOf(),
            onRefreshClick = {},
            onClearHistoryClick = {},
            onSearchImeSubmit = {},
        )
    }
}