package com.practicum.playlistmaker.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.domain.Resource
import com.practicum.playlistmaker.domain.Track
import com.practicum.playlistmaker.domain.TracksRepository
import com.practicum.playlistmaker.presentation.SearchState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(
    private val repository: TracksRepository
) : ViewModel() {

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _state = MutableStateFlow<SearchState>(SearchState.Empty)
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    fun onSearchTextChanged(changedText: String) {
        _searchText.value = changedText
        if (changedText.isEmpty()) {
            _state.value = SearchState.Empty
            return
        }
        searchDebounce()
    }

    private fun searchDebounce() {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_DELAY)
            searchTracks()
        }
    }

    fun searchTracks() {
        if (_searchText.value.isEmpty()) return

        _state.value = SearchState.Loading

        viewModelScope.launch {
            repository.searchTracks(_searchText.value)
                .collect { result ->
                    processResult(result)
                }
        }
    }

    private fun processResult(foundTracks: Resource<List<Track>>) {
        val tracks = mutableListOf<Track>()
        if (foundTracks.data != null) {
            tracks.addAll(foundTracks.data)
        }

        when (foundTracks) {
            is Resource.Success -> {
                if (tracks.isEmpty()) {
                    _state.value = SearchState.EmptyResult
                } else {
                    _state.value = SearchState.Content(tracks.map { it.toAppTrack() })
                }
            }

            is Resource.Error -> {
                _state.value = SearchState.Error(foundTracks.message ?: "")
            }
        }
    }

    fun clearSearch() {
        _searchText.value = ""
        _state.value = SearchState.Empty
    }

    companion object {
        private const val SEARCH_DEBOUNCE_DELAY = 2000L
    }
}