package com.practicum.playlistmaker.presentation

data class AppTrack(
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val artworkUrl100: String? = null
)