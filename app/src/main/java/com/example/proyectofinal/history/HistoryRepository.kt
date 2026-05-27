package com.example.proyectofinal.history

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object HistoryRepository {
    private val _entries = MutableStateFlow<List<HistoryEntry>>(emptyList())
    val entries: StateFlow<List<HistoryEntry>> = _entries

    fun add(entry: HistoryEntry) {
        // inserta el resultado mas reciente al inicio de la lista.
        _entries.value = listOf(entry) + _entries.value
    }

    fun createEntry(winnerName: String, loserName: String, winningHand: String): HistoryEntry {
        // formato de fecha y hora
        val timestamp = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
        return HistoryEntry(
            winnerName = winnerName,
            loserName = loserName,
            timestamp = timestamp,
            winningHand = winningHand
        )
    }
}
