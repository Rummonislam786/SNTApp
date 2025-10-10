package com.example.sntapp.note_features.presentation.notes

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
//import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort

import androidx.compose.material.icons.filled.Add

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.sntapp.note_features.presentation.notes.components.NoteItem
import com.example.sntapp.note_features.presentation.notes.components.OrderSelection
import com.example.sntapp.note_features.presentation.util.Screen
import kotlinx.coroutines.launch


@Composable
fun NotesScreen (navController : NavController, viewModel: NotesViewModel = hiltViewModel()){
    val state = viewModel.state.value
    val favoriteNotes = state.notes.filter { it.isFavorite }
    val otherNotes = state.notes.filter { !it.isFavorite }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = {
            navController.navigate(Screen.AddEditNoteScreen.route)
        },
                containerColor = MaterialTheme.colorScheme.primary){
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add note")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        content = { innerpadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerpadding).padding(16.dp))
            {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
                {
                    Text(
                        text = "My notes",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    IconButton(onClick = {
                        viewModel.onEvent(NotesEvent.ToggleOrderSection)
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.Sort, contentDescription = "Sort")
                    }
                }
                AnimatedVisibility(visible = state.isOrderSectionVisible, enter = fadeIn() + slideInVertically(), exit = fadeOut() + slideOutVertically()) {
                    OrderSelection(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), noteOrder = state.noteOrder,
                        onOrderChange = {
                            viewModel.onEvent(NotesEvent.Order(it))
                        })
                }
                Spacer(modifier = Modifier.height(16.dp))
                LazyVerticalGrid(modifier = Modifier.fillMaxSize(),columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(state.notes) { note ->
                        NoteItem(note = note, modifier = Modifier.fillMaxWidth().clickable{
                            navController.navigate(Screen.AddEditNoteScreen.route + "?noteId=${note.id}&noteColor=${note.color}")
                        }, onDeleteClick = {
                            viewModel.onEvent(NotesEvent.DeleteNote(note))
                            scope.launch {
                                val result = snackbarHostState.showSnackbar("Note deleted", "Undo")
                                if(result == SnackbarResult.ActionPerformed){
                                    viewModel.onEvent(NotesEvent.RestoreNote)
                                }
                            }
                        },
                        onFavoriteClick = {
                            val updatedFav = note.copy(isFavorite = !note.isFavorite)
                            viewModel.onEvent(NotesEvent.FavoriteNote(updatedFav))
                            scope.launch {
                                if (note.isFavorite) {
                                    snackbarHostState.showSnackbar("Note Unpinned")
                                }
                                else
                                snackbarHostState.showSnackbar("Note Pinned")
                            }
                        })

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    )
}