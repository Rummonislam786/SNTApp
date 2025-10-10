package com.example.sntapp.di

import android.app.Application
import androidx.room.Room

import com.example.sntapp.note_features.data.data_source.NoteDatabase
import com.example.sntapp.note_features.data.repo.NoteRepoImpl
import com.example.sntapp.note_features.domain.repo.NoteRepo
import com.example.sntapp.note_features.domain.use_cases.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideNoteDatabase(app: Application): NoteDatabase {
        return Room.databaseBuilder(app,NoteDatabase::class.java, NoteDatabase.DB_Name).build()
    }

    @Provides
    @Singleton
    fun provideNoteRepo(db: NoteDatabase): NoteRepo {
        return NoteRepoImpl(db.noteDao)
    }

    @Provides
    @Singleton
    fun provideNoteUseCases(repo: NoteRepo): NoteUseCases {
        return NoteUseCases(
            getNotesUseCase = GetNotesUseCase(repo),
            deleteNoteUseCase = DeleteNoteUseCase(repo),
            addNoteUseCase = AddNoteUseCase(repo),
            getSingleNoteUseCase = GetSingleNoteUseCase(repo),
            favoriteNoteUseCase = FavoriteNoteUseCase(repo)
        )
    }
}