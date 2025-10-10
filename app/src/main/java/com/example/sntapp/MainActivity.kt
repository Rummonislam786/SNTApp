package com.example.sntapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sntapp.note_features.domain.util.ThemePref
import com.example.sntapp.note_features.presentation.add_edit_notes.AddEditNoteScreen
import com.example.sntapp.note_features.presentation.notes.NotesScreen
import com.example.sntapp.note_features.presentation.util.Screen
import com.example.sntapp.ui.theme.SNTAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkMode by remember { mutableStateOf(ThemePref.isDarkMode(this)) }
            //LaunchedEffect(isDarkMode) {}
            SNTAppTheme(darkTheme = isDarkMode) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = Screen.NotesScreen.route) {
                        composable(route = Screen.NotesScreen.route) {
                            NotesScreen(navController = navController,isDarkMode = isDarkMode,
                                onThemeToggle = {
                                    isDarkMode = !isDarkMode
                                    ThemePref.setDarkMode(this@MainActivity, isDarkMode)
                                })
                        }
                        composable(route = Screen.AddEditNoteScreen.route + "?noteId={noteId}&noteColor={noteColor}"
                        , arguments = listOf(navArgument(name = "noteId"){
                            type = androidx.navigation.NavType.IntType
                            defaultValue = -1
                        }, navArgument(name = "noteColor"){
                            type = androidx.navigation.NavType.IntType
                            defaultValue = -1
                        })){
                            val color = it.arguments?.getInt("noteColor") ?: -1
                            AddEditNoteScreen(navController = navController, noteColor = color)
                        }
                    }
                }
            }
        }
    }
}

