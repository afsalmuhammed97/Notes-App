package com.dev.notes.feature_notes.presentation.notes.util

sealed class Screen(val rout: String){
    object NoteScreen: Screen("notes_screen")
    object AddEditeNoteScreen: Screen("add_edite_notes_screen")

}