package com.example.sntapp.note_features.presentation.notes

import com.example.sntapp.note_features.domain.model.Note
import com.example.sntapp.note_features.domain.util.NoteOrder

sealed class NotesEvent {
    data class Order(val noteOrder: NoteOrder): NotesEvent()
    data class DeleteNote(val note: Note): NotesEvent()
    data class FavoriteNote(val note: Note): NotesEvent()
    data class Search(val query: String) : NotesEvent()
    object RestoreNote: NotesEvent()
    object ToggleOrderSection: NotesEvent()

}