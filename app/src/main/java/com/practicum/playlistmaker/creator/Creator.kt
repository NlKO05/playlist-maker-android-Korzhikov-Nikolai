package com.practicum.playlistmaker.creator

import com.practicum.playlistmaker.data.network.ITunesApiService
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.domain.TracksRepository
import com.practicum.playlistmaker.data.repository.TracksRepositoryImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Creator {

    private const val BASE_URL = "https://itunes.apple.com"

    private val apiService: ITunesApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ITunesApiService::class.java)
    }

    fun provideTracksRepository(): TracksRepository {
        val networkClient = RetrofitNetworkClient(apiService)
        return TracksRepositoryImpl(networkClient)
    }
}