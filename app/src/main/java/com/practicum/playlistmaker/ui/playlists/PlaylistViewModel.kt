package com.practicum.playlistmaker.ui.playlists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.domain.Playlist
import com.practicum.playlistmaker.domain.PlaylistsRepository
import com.practicum.playlistmaker.domain.Track
import com.practicum.playlistmaker.domain.TracksLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlaylistViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val tracksLocalRepository: TracksLocalRepository
) : ViewModel() {

    val playlists: StateFlow<List<Playlist>> = playlistsRepository
        .getAllPlaylists()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun getPlaylist(id: Long): Flow<Playlist?> = playlistsRepository.getPlaylist(id)

    fun createNewPlaylist(name: String, description: String, coverUrl: String? = null) {
        viewModelScope.launch {
            playlistsRepository.addNewPlaylist(name, description, coverUrl)
        }
    }

    fun addTrackToPlaylist(track: Track, playlistId: Long) {
        viewModelScope.launch {
            tracksLocalRepository.insertTrackToPlaylist(track, playlistId)
        }
    }

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        viewModelScope.launch {
            tracksLocalRepository.updateTrackFavoriteStatus(track, isFavorite)
        }
    }

    fun getTrackByNameAndArtist(track: Track): Flow<Track?> = tracksLocalRepository.getTrackByNameAndArtist(track)
}