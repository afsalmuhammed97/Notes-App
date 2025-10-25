package com.dev.notes.feature_notes.domain.use_case

import com.dev.notes.feature_notes.domain.model.Note
import com.dev.notes.feature_notes.domain.repository.NoteRepository
import com.dev.notes.feature_notes.domain.util.NoteOrder
import com.dev.notes.feature_notes.domain.util.OrderType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Locale

class GetNotes(private val repository: NoteRepository) {

    operator fun  invoke(noteOrder: NoteOrder=NoteOrder.Date(OrderType.Descending)):Flow<List<Note>>{

        return repository.getNotes().map { notes->

            when(noteOrder.orderType){
                is OrderType.Ascending->{
                    when(noteOrder){
                        is NoteOrder.Tittle->notes.sortedBy { it.tittle. lowercase(Locale.ROOT)}
                        is NoteOrder.Color->notes.sortedBy { it.timeStamp }
                        is NoteOrder.Date->notes.sortedBy { it.colour }
                    }
                }
                is OrderType.Descending->{

                    when(noteOrder){
                        is NoteOrder.Tittle->notes.sortedByDescending { it.tittle. lowercase(Locale.ROOT) }
                        is NoteOrder.Color->notes.sortedByDescending { it.timeStamp }
                        is NoteOrder.Date->notes.sortedByDescending { it.colour }
                    }

                }
            }
        }

    }
}