package com.example.lyricslens.data.remote

import com.example.lyricslens.BuildConfig
import com.example.lyricslens.domain.model.TranslateRequest
import com.example.lyricslens.domain.model.TranslateResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Thin wrapper around the backend's REST endpoint (POST /translate), which is
 * itself a thin wrapper around the MCP "translate_lyrics" tool. The Android app
 * never speaks MCP directly — see PROJECT_ROADMAP.md section 1 for why.
 */
@Singleton
class LyricsApiService @Inject constructor() {

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    private val baseUrl = BuildConfig.BASE_URL

    suspend fun translateLyrics(lyrics: String, targetLanguage: String): TranslateResponse {
        return client.post("${baseUrl}translate") {
            contentType(ContentType.Application.Json)
            setBody(TranslateRequest(lyrics = lyrics, targetLanguage = targetLanguage))
        }.body()
    }
}