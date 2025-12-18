package com.practicum.playlistmaker.data.repository

import com.practicum.playlistmaker.data.local.DatabaseMock
import com.practicum.playlistmaker.domain.PlaylistsRepository
import com.practicum.playlistmaker.domain.Playlist
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.Flow

class PlaylistsRepositoryImpl(
    private val database: DatabaseMock
) : PlaylistsRepository {

    override fun getAllPlaylists(): Flow<List<Playlist>> = database.getAllPlaylists()

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> = database.getPlaylist(playlistId)

    override suspend fun addNewPlaylist(name: String, description: String, coverUrl: String?) = withContext(Dispatchers.IO) {
        database.addNewPlaylist(name, description, coverUrl)
    }

    override suspend fun deletePlaylistById(id: Long) = withContext(Dispatchers.IO) {
        database.deletePlaylistById(id)
    }
}