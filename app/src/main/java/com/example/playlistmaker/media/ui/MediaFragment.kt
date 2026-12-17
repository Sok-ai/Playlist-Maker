package com.example.playlistmaker.media.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.lifecycle.asFlow
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.library.ui.LibraryFragment
import com.example.playlistmaker.media.ui.nested_fragments.PlaylistDetailFragment
import com.example.playlistmaker.media.ui.view_model.FavoriteViewModel
import com.example.playlistmaker.media.ui.view_model.PlaylistViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class MediaFragment : Fragment() {
    private val favoriteViewModel: FavoriteViewModel by viewModel<FavoriteViewModel>()
    private val playlistViewModel: PlaylistViewModel by viewModel<PlaylistViewModel>()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )
            setContent {
                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()

                val favoriteList by favoriteViewModel.observeFavoriteList()
                    .observeAsState(emptyList())
                val playlistList by playlistViewModel.observePlaylists()
                    .observeAsState(emptyList())
                val navigationToLibrary by favoriteViewModel.observeNavigateToLibrary()
                    .observeAsState()

                LaunchedEffect(Unit) {
                    val savedStateHandle = findNavController()
                        .currentBackStackEntry
                        ?.savedStateHandle ?: return@LaunchedEffect

                    savedStateHandle
                        .getLiveData<String>(CreatePlaylistFragment.KEY_PLAYLIST_CREATED)
                        .asFlow()
                        .collect { playlistName ->
                            if (!playlistName.isNullOrBlank()) {
                                savedStateHandle.remove<String>(CreatePlaylistFragment.KEY_PLAYLIST_CREATED)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = getString(
                                            R.string.playlist_created_message,
                                            playlistName
                                        )
                                    )
                                }
                            }
                        }
                }

                LaunchedEffect(navigationToLibrary) {
                    val song = navigationToLibrary ?: return@LaunchedEffect

                    favoriteViewModel.resetNavigation()

                    findNavController().navigate(
                        R.id.action_mediaFragment_to_libraryFragment,
                        LibraryFragment.createArgs(song),
                        navOptions {
                            launchSingleTop = true
                        }
                    )
                }

                PlaylistMakerTheme {
                    MediaScreen(
                        snackbarHostState = snackbarHostState,
                        favoriteList = favoriteList,
                        onFavoriteItemClick = { song ->
                            favoriteViewModel.onSongClickListener(song)
                        },
                        playlistList = playlistList,
                        onPlaylistItemClick = { playlist ->
                            findNavController().navigate(
                                resId = R.id.action_mediaFragment_to_playlistDetailFragment,
                                args = PlaylistDetailFragment.createArgs(playlist.id)
                            )
                        },
                        onCreatePlaylistClick = {
                            findNavController()
                                .navigate(
                                    R.id.action_mediaFragment_to_createPlaylistFragment
                                )
                        },
                    )
                }
            }
        }
    }
}