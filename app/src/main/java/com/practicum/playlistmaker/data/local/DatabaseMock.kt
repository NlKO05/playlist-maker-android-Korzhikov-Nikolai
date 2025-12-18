package com.practicum.playlistmaker.data.local

import com.practicum.playlistmaker.domain.Playlist
import com.practicum.playlistmaker.domain.Track
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DatabaseMock {

    private companion object {
        const val MOCK_DELAY_SHORT = 150L
        const val MOCK_DELAY_LONG = 200L
    }

    private val playlists = mutableListOf<Playlist>().synchronized()
    private val tracksMeta = mutableMapOf<Track, TrackMeta>().synchronized()

    private data class TrackMeta(var playlistId: Long = 0L, var favorite: Boolean = false)

    private fun <T> MutableList<T>.synchronized() = synchronized(this) { this }
    private fun <K, V> MutableMap<K, V>.synchronized() = synchronized(this) { this }

    private fun fillPlaylist(pl: Playlist): Playlist {
        val plTracks = tracksMeta.entries
            .filter { it.value.playlistId == pl.id }
            .map { it.key }
        return pl.copy(tracks = plTracks)
    }

    fun getAllPlaylists(): Flow<List<Playlist>> = flow {
        delay(MOCK_DELAY_LONG)
        val filled = playlists.map { fillPlaylist(it) }
        emit(filled)
    }

    fun getPlaylist(id: Long): Flow<Playlist?> = flow {
        delay(MOCK_DELAY_SHORT)
        val found = playlists.find { it.id == id }?.let { fillPlaylist(it) }
        emit(found)
    }

    fun addNewPlaylist(name: String, description: String, coverUrl: String? = null) {
        val newId = (playlists.maxOfOrNull { it.id } ?: 0L) + 1L
        playlists.add(Playlist(id = newId, name = name, description = description, tracks = emptyList(), coverUrl = coverUrl))
    }

    fun deletePlaylistById(playlistId: Long) {
        playlists.removeIf { it.id == playlistId }
        tracksMeta.forEach { (_, meta) ->
            if (meta.playlistId == playlistId) meta.playlistId = 0L
        }
    }

    fun insertOrUpdateTrackInPlaylist(track: Track, playlistId: Long) {
        val meta = tracksMeta.getOrPut(track) { TrackMeta() }
        meta.playlistId = playlistId
    }

    fun removeTrackFromPlaylist(track: Track) {
        tracksMeta.remove(track)
    }

    fun getFavoriteTracks(): Flow<List<Track>> = flow {
        delay(MOCK_DELAY_SHORT)
        val favorites = tracksMeta.entries.filter { it.value.favorite }.map { it.key }
        emit(favorites)
    }

    fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        val meta = tracksMeta.getOrPut(track) { TrackMeta() }
        meta.favorite = isFavorite
    }

    fun findTrackByNameAndArtist(track: Track): Flow<Track?> = flow {
        delay(MOCK_DELAY_SHORT)
        emit(tracksMeta.keys.firstOrNull { it.trackName == track.trackName && it.artistName == track.artistName })
    }
}