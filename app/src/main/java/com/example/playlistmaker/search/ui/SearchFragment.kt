package com.example.playlistmaker.search.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.example.playlistmaker.R
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.library.ui.LibraryFragment
import com.example.playlistmaker.search.domain.model.SearchResult
import com.example.playlistmaker.search.ui.view_model.SearchViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class SearchFragment : Fragment() {
    private val viewModel: SearchViewModel by viewModel<SearchViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val networkState by viewModel.observeStateNetwork()
                    .observeAsState(SearchResult.Idle)
                val navigationToPlayer by viewModel.observeNavigationToPlayer().observeAsState()
                val historySongList by viewModel.observeHistory().observeAsState(emptyList())
                var query by rememberSaveable { mutableStateOf("") }

                LaunchedEffect(navigationToPlayer) {
                    val song = navigationToPlayer ?: return@LaunchedEffect

                    viewModel.resetNavigation()
                    viewModel.resetSearch()
                    query = ""

                    findNavController().navigate(
                        R.id.action_searchFragment_to_libraryFragment,
                        LibraryFragment.createArgs(song)
                    )
                }

                PlaylistMakerTheme {
                    SearchScreen(
                        searchState = networkState,
                        onResultSongClick = { viewModel.onSongClicked(it) },
                        historySongList = historySongList,
                        onHistorySongClick = { viewModel.onSongHistoryClicked(it) },
                        query = query,
                        onQueryChange = { newText ->
                            query = newText
                            if (newText.isEmpty()) viewModel.clearSongsList()
                            else viewModel.requestToNetwork(newText)
                        },
                        onRefreshClick = { viewModel.repeatRequest() },
                        onClearHistoryClick = { viewModel.clearHistory() },
                        onSearchImeSubmit = { viewModel.searchSongs(query) }
                    )
                }
            }
        }
    }
}