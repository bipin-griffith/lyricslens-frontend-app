package com.example.lyricslens.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lyricslens.data.repository.LyricsRepository
import com.example.lyricslens.domain.model.TranslatedLine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface LyricsUiState {
    data object Idle : LyricsUiState
    data object Loading : LyricsUiState
    data class Success(val lines: List<TranslatedLine>) : LyricsUiState
    data class Error(val message: String) : LyricsUiState
}

@HiltViewModel
class LyricsViewModel @Inject constructor(
    private val repository: LyricsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<LyricsUiState>(LyricsUiState.Idle)
    val uiState: StateFlow<LyricsUiState> = _uiState.asStateFlow()

    fun translate(lyrics: String, targetLanguage: String) {
        if (lyrics.isBlank()) {
            _uiState.value = LyricsUiState.Error("Paste some lyrics first.")
            return
        }
        _uiState.value = LyricsUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                LyricsUiState.Success(repository.getTranslatedLyrics(lyrics, targetLanguage))
            } catch (e: Exception) {
                LyricsUiState.Error(e.message ?: "Something went wrong. Is the backend running?")
            }
        }
    }
}