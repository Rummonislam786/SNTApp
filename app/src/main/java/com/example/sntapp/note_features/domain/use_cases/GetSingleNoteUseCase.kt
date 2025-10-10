package com.example.sntapp.note_features.domain.use_cases

import com.example.sntapp.note_features.domain.model.Note
import com.example.sntapp.note_features.domain.repo.NoteRepo

class GetSingleNoteUseCase (private val repo: NoteRepo){
    suspend operator fun invoke(id: Int): Note?{
        return repo.getNoteById(id)
    }
}