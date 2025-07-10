package com.dev.notes.feature_notes.presentation.notes

import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.util.NoteOrder
import com.dev.notes.feature_notes.domain.util.OrderType

data class NotesState(
    val notes:List<Note> = emptyList(),
    val noteOrder: NoteOrder=NoteOrder.Dates(OrderType.descenting) ,
    val isOrderSectionVisible:Boolean=false
)
