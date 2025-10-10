package com.example.sntapp.note_features.data.repo

import com.example.sntapp.note_features.data.data_source.NoteDao
import com.example.sntapp.note_features.domain.model.Note
import com.example.sntapp.note_features.domain.repo.NoteRepo
import kotlinx.coroutines.flow.Flow

class NoteRepoImpl(
    private val dao: NoteDao
) : NoteRepo {

    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes()
    }

    override suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)
    }

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }
}