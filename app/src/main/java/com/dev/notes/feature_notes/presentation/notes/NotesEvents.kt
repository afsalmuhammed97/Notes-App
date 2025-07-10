package com.dev.notes.feature_notes.presentation.notes

import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.util.NoteOrder

sealed class NotesEvents{
    data class Order(val noteOrder: NoteOrder):NotesEvents()
    data class DeleteNote(val note:Note):NotesEvents()
    object RestoreNoteEvent:NotesEvents()
    object ToggleOrderSection:NotesEvents()

}
