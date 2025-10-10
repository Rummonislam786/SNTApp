package com.example.sntapp.note_features.domain.use_cases

import com.example.sntapp.note_features.presentation.notes.NotesEvent

data class NoteUseCases(
    val getNotesUseCase: GetNotesUseCase,
    val deleteNoteUseCase: DeleteNoteUseCase,
    val addNoteUseCase: AddNoteUseCase,
    val getSingleNoteUseCase: GetSingleNoteUseCase,
    val favoriteNoteUseCase: FavoriteNoteUseCase
)
