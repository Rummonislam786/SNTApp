package com.example.sntapp.note_features.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.sntapp.note_features.domain.model.Note

@Database(
    entities = [Note::class],
    version = 1,
    exportSchema = false
)
abstract class NoteDatabase: RoomDatabase() {
    abstract val noteDao: NoteDao
    companion object {
        const val DB_Name = "note_db"
    }
}