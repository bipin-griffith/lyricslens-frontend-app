package com.example.lyricslens.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.lyricslens.ui.viewmodel.LyricsUiState
import com.example.lyricslens.ui.viewmodel.LyricsViewModel

/**
 * MVP screen: paste lyrics, pick a target language, hit translate, read the
 * result. Deliberately simple — this is the Phase 2 starting point, not the
 * finished product (no loading skeletons, no animations, no history yet).
 */
@Composable
fun LyricsScreen(viewModel: LyricsViewModel = hiltViewModel()) {
    var lyricsInput by remember { mutableStateOf("") }
    var targetLanguage by remember { mutableStateOf("en") }
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("LyricsLens", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = lyricsInput,
            onValueChange = { lyricsInput = it },
            label = { Text("Paste lyrics here") },
            modifier = Modifier.fillMaxWidth().height(140.dp)
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = targetLanguage,
            onValueChange = { targetLanguage = it },
            label = { Text("Target language code (e.g. en, hi, es)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { viewModel.translate(lyricsInput, targetLanguage) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Translate")
        }
        Spacer(Modifier.height(16.dp))

        when (val state = uiState) {
            is LyricsUiState.Idle -> Text("Paste a few lines to get started.")
            is LyricsUiState.Loading -> CircularProgressIndicator()
            is LyricsUiState.Error -> Text(
                "⚠ ${state.message}",
                color = MaterialTheme.colorScheme.error
            )
            is LyricsUiState.Success -> LazyColumn {
                items(state.lines) { line ->
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        Text(line.original, style = MaterialTheme.typography.bodyLarge)
                        Text(line.translation, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            line.meaning,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Divider(modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}