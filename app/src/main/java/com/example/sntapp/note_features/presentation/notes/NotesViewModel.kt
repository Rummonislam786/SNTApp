package com.example.sntapp.note_features.presentation.notes

import androidx.lifecycle.ViewModel
import com.example.sntapp.note_features.domain.use_cases.NoteUseCases
import dagger.hilt.android.lifecycle.HiltViewModel

import androidx.compose.runtime.*
import androidx.lifecycle.viewModelScope
import com.example.sntapp.note_features.domain.model.Note
import com.example.sntapp.note_features.domain.util.NoteOrder
import com.example.sntapp.note_features.domain.util.OrderType
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(private val noteUseCases: NoteUseCases): ViewModel(){

    private val _state = mutableStateOf(NotesState())
    val state: State<NotesState> = _state

    private var recentlyDeletedNote: Note? = null

    private var getNotesJob: Job? = null

    init{
        getNotes(NoteOrder.Date(OrderType.Descending))
    }

    fun onEvent(event: NotesEvent){
        when(event){
            is NotesEvent.Order -> {
                if(state.value.noteOrder::class == event.noteOrder::class &&
                        state.value.noteOrder.orderType == event.noteOrder.orderType){
                    return
                }
                getNotes(event.noteOrder)
            }
            is NotesEvent.DeleteNote -> {
                viewModelScope.launch {
                    noteUseCases.deleteNoteUseCase(event.note)
                    recentlyDeletedNote = event.note
                }
            }
            is NotesEvent.RestoreNote -> {
                viewModelScope.launch {
                    noteUseCases.addNoteUseCase(recentlyDeletedNote ?: return@launch)
                    recentlyDeletedNote = null
                }
            }
            is NotesEvent.ToggleOrderSection -> {
                _state.value = state.value.copy(
                    isOrderSectionVisible = !state.value.isOrderSectionVisible
                )
            }
            is NotesEvent.Search -> {
                _state.value = state.value.copy(searchQuery = event.query)
                getNotes(state.value.noteOrder)
            }

            is NotesEvent.FavoriteNote -> {
                viewModelScope.launch {
                    noteUseCases.favoriteNoteUseCase(event.note)
                }
            }
        }
    }
    private fun getNotes(noteOrder: NoteOrder) {
        getNotesJob?.cancel()
        getNotesJob = noteUseCases.getNotesUseCase(noteOrder).onEach { notes ->
            val filteredNotes = if (state.value.searchQuery.isBlank()) {
                notes
            } else {
                notes.filter {
                    it.title.contains(state.value.searchQuery, ignoreCase = true) ||
                            it.content.contains(state.value.searchQuery, ignoreCase = true)
                }
            }
            _state.value = state.value.copy(
                notes = filteredNotes,
                noteOrder = noteOrder
            )
        }.launchIn(viewModelScope)
    }
}