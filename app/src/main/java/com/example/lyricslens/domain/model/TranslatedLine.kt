package com.example.lyricslens.domain.model

import kotlinx.serialization.Serializable

/**
 * One line of a song, its translation, and a short plain-language explanation
 * of what it actually means (idiom/slang aware — not a literal word-for-word dump).
 */
@Serializable
data class TranslatedLine(
    val original: String,
    val translation: String,
    val meaning: String
)

@Serializable
data class TranslateRequest(
    val lyrics: String,
    val targetLanguage: String // e.g. "en", "hi", "es" (ISO 639-1)
)

@Serializable
data class TranslateResponse(
    val lines: List<TranslatedLine>
)