package com.practicum.playlistmaker.domain

import com.practicum.playlistmaker.presentation.AppTrack
import java.text.SimpleDateFormat
import java.util.Locale

data class Track(
    val trackId: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
    val artworkUrl100: String?,
    val previewUrl: String?,
    var favorite: Boolean = false,
    var playlistId: Long = 0
) {
    fun toAppTrack(): AppTrack {
        val trackTime = SimpleDateFormat("mm:ss", Locale.getDefault()).format(trackTimeMillis)
        return AppTrack(trackName, artistName, trackTime, artworkUrl100)
    }
}