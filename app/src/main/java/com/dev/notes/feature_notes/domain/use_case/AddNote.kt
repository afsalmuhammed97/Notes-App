package com.dev.notes.feature_notes.domain.use_case

import com.dev.notes.feature_notes.domain.model.InvalidNoteException
import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.repository.NoteRepository
import kotlin.jvm.Throws

class AddNote(private val repository: NoteRepository) {

    @Throws(InvalidNoteException::class)
    suspend operator fun invoke(note: Note){


        if (note.tittle.isBlank()){
            throw InvalidNoteException("The tittle of the note can't be empty")
        }
        if (note.content.isBlank()){
            throw InvalidNoteException("The content of the note can't be empty")
        }
          repository.insertNote(note)
    }
}