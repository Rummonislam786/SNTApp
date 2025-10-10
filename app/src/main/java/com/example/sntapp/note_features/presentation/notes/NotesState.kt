package com.example.sntapp.note_features.presentation.notes

import com.example.sntapp.note_features.domain.model.Note
import com.example.sntapp.note_features.domain.util.NoteOrder
import com.example.sntapp.note_features.domain.util.OrderType

data class NotesState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false,
    val searchQuery: String = ""
)