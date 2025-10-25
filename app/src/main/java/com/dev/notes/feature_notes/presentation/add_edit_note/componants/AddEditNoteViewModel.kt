package com.dev.notes.feature_notes.presentation.add_edit_note.componants

import android.provider.ContactsContract.CommonDataKinds.Event
import android.provider.ContactsContract.CommonDataKinds.Note
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.notes.feature_notes.domain.model.InvalidNoteException
import com.dev.notes.feature_notes.domain.use_case.NotesUseCases
import com.dev.notes.feature_notes.presentation.notes.NotesTextFiledState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor (
    private val notesUseCases: NotesUseCases,
    savedStateHandle:SavedStateHandle
):ViewModel(){

    private val _noteTittle = mutableStateOf(NotesTextFiledState(hint = "Enter tittle..."))
    val noteTittle:State<NotesTextFiledState> =_noteTittle

    private val _noteContent = mutableStateOf(NotesTextFiledState(hint = "Enter some content"))
    val noteContent:State<NotesTextFiledState> =_noteContent

    private val _noteColor = mutableStateOf<Int>(com.dev.notes.feature_notes.domain.model.Note.noteColours.random().toArgb())
    val noteColor:State<Int> =_noteColor

    private val _evenFlow= MutableSharedFlow<UiEvent>()
    val   eventflow=_evenFlow.asSharedFlow()


 private var currentNoteId:Int? = null

    init {
        savedStateHandle.get<Int>("noteId")?.let { noteId ->
            if (noteId!= -1){
                viewModelScope.launch {
                    notesUseCases.getNote(noteId)?.also { note->
                        currentNoteId =note.id
                        _noteTittle.value=noteTittle.value.copy(
                            text = note.tittle,
                            isVisible = false
                        )
                        _noteContent.value=noteContent.value.copy(
                            text = note.content,
                            isVisible = false
                        )
                        _noteColor.value=note.colour


                    }
                }
            }
        }

    }

    fun onEvent(event:AddEditNoteEvent){



        when(event){
            is AddEditNoteEvent.EnteredTittle->{
                _noteTittle.value=noteTittle.value.copy(text = event.value)

            }
            is AddEditNoteEvent.ChangeTittleFocus->{
                _noteTittle.value=noteTittle.value.copy(
                    isVisible = !event.focusState.isFocused && noteTittle.value.text.isBlank()
                )

            }

            is AddEditNoteEvent.EnteredContent->{
                _noteContent.value=noteContent.value.copy(text = event.value)

            }
            is AddEditNoteEvent.ChangeContentFocus->{
                _noteContent.value=noteContent.value.copy(
                    isVisible = !event.focusState.isFocused && noteContent.value.text.isBlank()
                )

            }
            is AddEditNoteEvent.ChangeColor->{
                _noteColor.value=event.color
            }
            is AddEditNoteEvent.SaveNote->{
                viewModelScope.launch {
                    try {
                        notesUseCases.addNote(
                            com.dev.notes.feature_notes.domain.model.Note(
                                tittle = noteTittle.value.text,
                                content = noteContent.value.text,
                                timeStamp =System.currentTimeMillis(),
                                colour = noteColor.value

                            )
                        )
                        _evenFlow.emit(UiEvent.SaveNote)
                    }catch (e:InvalidNoteException){
                            _evenFlow.emit(UiEvent.ShowSnackbar(
                                message = e.message?: "Couldn't save note"
                            ))

                    }
                }
            }
        }

    }

 sealed class UiEvent {
     data class ShowSnackbar(val message:String):UiEvent()
     object  SaveNote:UiEvent()
 }

}