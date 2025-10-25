package com.dev.notes.feature_notes.presentation.notes

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.use_case.NotesUseCases
import com.dev.notes.feature_notes.domain.util.NoteOrder
import com.dev.notes.feature_notes.domain.util.OrderType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(private val noteUseCases: NotesUseCases):ViewModel(){


    private val _state= mutableStateOf(NotesState())
    val state:State<NotesState> = _state

    private var recentDeletedNote:Note? = null

    private var getNotesJob: Job? = null

    init {
        getNotes(NoteOrder.Date(OrderType.Descending))
    }
    fun onEvent(event: NotesEvents){

        when(event){

            is NotesEvents.Order->{
                if (state.value.noteOrder::class.java==event.noteOrder::class.java &&
                    state.value.noteOrder.orderType::class.java==event.noteOrder.orderType){
                    return

                }
            }
            is NotesEvents.DeleteNote->{
                viewModelScope.launch {
                    noteUseCases.deleteNote(event.note)
                    recentDeletedNote=event.note
                }
            }
            is NotesEvents.RestoreNoteEvent->{
                viewModelScope.launch {
                    noteUseCases.addNote(recentDeletedNote?:return@launch)
                    recentDeletedNote=null
                }
            }
            is NotesEvents.ToggleOrderSection->{
           _state.value=state.value.copy(
               isOrderSectionVisible = !state.value.isOrderSectionVisible
           )
            }

        }
    }

    private fun getNotes(noteOrder: NoteOrder){
        getNotesJob?.cancel()
        getNotesJob= noteUseCases.getNotes( noteOrder)
            .onEach {notes ->
                _state.value=state.value.copy(
                   notes =  notes,
                    noteOrder = noteOrder
                )


            }.launchIn(viewModelScope)
    }
}