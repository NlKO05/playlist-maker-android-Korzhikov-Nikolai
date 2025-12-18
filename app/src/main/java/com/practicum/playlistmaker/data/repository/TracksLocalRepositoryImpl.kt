package com.practicum.playlistmaker.data.repository

import com.practicum.playlistmaker.data.local.DatabaseMock
import com.practicum.playlistmaker.domain.Track
import com.practicum.playlistmaker.domain.TracksLocalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TracksLocalRepositoryImpl(
    private val database: DatabaseMock
) : TracksLocalRepository {

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) = withContext(Dispatchers.IO) {
        database.insertOrUpdateTrackInPlaylist(track, playlistId)
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) = withContext(Dispatchers.IO) {
        database.removeTrackFromPlaylist(track)
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        database.updateTrackFavoriteStatus(track, isFavorite)
    }

    override fun getFavoriteTracks() = database.getFavoriteTracks()

    override fun getTrackByNameAndArtist(track: Track) = database.findTrackByNameAndArtist(track)
}
