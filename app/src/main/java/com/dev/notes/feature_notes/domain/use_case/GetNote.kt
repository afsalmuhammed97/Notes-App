package com.dev.notes.feature_notes.domain.use_case

import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.repository.NoteRepository

class GetNote(private val repository: NoteRepository) {

    suspend operator fun  invoke(id: Int):Note?{
        return  repository.getNotesById(id)
    }
}