package com.example.playlistmaker

import kotlinx.coroutines.delay

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}

class TracksRepositoryImpl : TracksRepository {
    private val tracksDto = listOf(
        Track(1, "Yesterday (Remastered 2009)", "The Beatles", "2:05"),
        Track(2, "Here Comes The Sun (Remastered...)", "The Beatles", "3:07"),
        Track(3, "No Reply", "The Beatles", "2:32"),
        Track(4, "Let It Be", "The Beatles", "4:03"),
        Track(5, "Girl", "The Beatles", "2:18"),
        Track(6, "Michelle", "The Beatles", "2:47"),
        Track(7, "Eleanor Rigby", "The Beatles", "3:18"),
        Track(8, "Come Together", "The Beatles", "4:19")
    )

    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000) // Имитация загрузки из сети
        return tracksDto.filter {
            it.trackName.contains(expression, ignoreCase = true) ||
                    it.artistName.contains(expression, ignoreCase = true)
        }
    }
}