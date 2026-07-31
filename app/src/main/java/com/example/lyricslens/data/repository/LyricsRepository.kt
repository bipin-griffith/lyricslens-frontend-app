package com.example.lyricslens.data.repository

import com.example.lyricslens.data.remote.LyricsApiService
import com.example.lyricslens.domain.model.TranslatedLine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LyricsRepository @Inject constructor(
    private val api: LyricsApiService
) {
    suspend fun getTranslatedLyrics(lyrics: String, targetLanguage: String): List<TranslatedLine> {
        // TODO (Phase 2): check Room cache first before hitting the network.
        return api.translateLyrics(lyrics, targetLanguage).lines
    }
}