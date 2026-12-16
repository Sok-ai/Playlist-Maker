package com.example.playlistmaker.search.ui.view_model

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.core.domain.model.Song
import com.example.playlistmaker.search.domain.api.SearchInteractor
import com.example.playlistmaker.search.domain.model.SearchResult
import com.example.playlistmaker.search.domain.model.SearchResult.Empty
import com.example.playlistmaker.search.domain.model.SearchResult.Error
import com.example.playlistmaker.search.domain.model.SearchResult.Idle
import com.example.playlistmaker.search.domain.model.SearchResult.Loading
import com.example.playlistmaker.search.domain.model.SearchResult.Success
import com.example.playlistmaker.utils.SingleLiveEvent
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SearchViewModel(private val interactor: SearchInteractor) : ViewModel() {
    private val _query = MutableLiveData("")
    fun observeQuery(): LiveData<String> = _query
    private var searchDebounceJob: Job? = null
    private var clickDebounceJob: Job? = null
    private var searchRequestJob: Job? = null
    private val _searchHistory = MutableLiveData(interactor.getHistory())
    fun observeHistory(): LiveData<List<Song>> = _searchHistory

    private val _isClickAllowed = MutableLiveData(true)
    fun observeDebounceClick(): LiveData<Boolean> = _isClickAllowed

    private val _navigationToPlayer = SingleLiveEvent<Song?>()
    fun observeNavigationToPlayer(): LiveData<Song?> = _navigationToPlayer

    private val _stateNetwork = MutableLiveData<SearchResult>()
    fun observeStateNetwork(): LiveData<SearchResult> = _stateNetwork

    private var lastRequest: String? = null

    fun resetNavigation() {
        _navigationToPlayer.value = null
    }

    fun addToHistory(song: Song) {
        interactor.addToHistory(song)
        _searchHistory.postValue(interactor.getHistory())
    }

    fun updateQuery(text: String) {
        _query.value = text
    }

    fun clearHistory() {
        interactor.clearHistory()
        _searchHistory.postValue(interactor.getHistory())
    }

    fun clearSongsList() {
        searchDebounceJob?.cancel()
        searchDebounceJob = null
        searchRequestJob?.cancel()
        searchRequestJob = null
        lastRequest = null
        _stateNetwork.value = Idle
    }

    fun onSongHistoryClicked(song: Song) {
        if (_isClickAllowed.value ?: false) {
            _isClickAllowed.postValue(false)
            _navigationToPlayer.value = song
            allowNextRequest()
        }
    }

    fun onSongClicked(song: Song) {
        if (_isClickAllowed.value ?: false) {
            addToHistory(song)
            _isClickAllowed.postValue(false)
            _navigationToPlayer.value = song
            allowNextRequest()
        }
    }

    private fun allowNextRequest() {
        clickDebounceJob = viewModelScope.launch {
            delay(CLICK_DEBOUNCE)
            _isClickAllowed.postValue(true)
        }
    }

    fun repeatRequest() {
        searchSongs(lastRequest ?: "")
    }

    fun requestToNetwork(inputText: String) {
        if (lastRequest != inputText && inputText.isNotEmpty()) {
            this.lastRequest = inputText

            searchDebounceJob?.cancel()

            searchDebounceJob = viewModelScope.launch {
                delay(SEARCH_DELAY_DEBOUNCE)
                searchSongs(inputText)
            }
        } else {
            searchDebounceJob?.cancel()
        }
    }

    private fun stateSetup(state: SearchResult) {
        _stateNetwork.value = state
    }

    fun searchSongs(input: String) {
        if (input.isNotEmpty()) {
            searchRequestJob?.cancel()
            stateSetup(Loading)
            searchRequestJob = viewModelScope.launch {
                interactor
                    .searchSongs(input)
                    .collect { result ->
                        processResult(result)
                    }
            }
        }
    }

    private fun processResult(state: SearchResult) {
        when (state) {
            is Success -> {
                if (state.songs.isNotEmpty()) {
                    stateSetup(Success(state.songs))
                } else {
                    stateSetup(Empty)
                }
            }

            is Empty -> stateSetup(Empty)
            is Error -> {
                stateSetup(Error)
            }

            Loading, Idle -> {}
        }
    }

    companion object {
        const val SEARCH_DELAY_DEBOUNCE = 2000L
        const val CLICK_DEBOUNCE = 500L
    }
}