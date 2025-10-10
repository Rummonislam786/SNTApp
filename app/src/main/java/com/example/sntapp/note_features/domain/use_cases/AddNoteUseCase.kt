package com.example.sntapp.note_features.domain.use_cases

import android.util.Log
import com.example.sntapp.note_features.domain.model.*
import com.example.sntapp.note_features.domain.repo.NoteRepo

class AddNoteUseCase (private val repo: NoteRepo){
    suspend operator fun invoke(note: Note){
        if(note.title.isBlank()){
            throw InvalidNoteException("The title of the note can't be empty.")
        }
        if(note.content.isBlank()){
            throw InvalidNoteException("The content of the note can't be empty.")
        }

        repo.insertNote(note)
    }
}