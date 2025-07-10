package com.dev.notes.feature_notes.domain.model

import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes")
data class Note(
    val tittle: String,
    val content:String,
    val timeStamp:Long,
    val colour:Int,
    @PrimaryKey val id:Int?=null
){
    companion object{
        val noteColours= listOf(Red, LightGray, Gray, Blue, Cyan)
    }
}

class InvalidNoteException(message:String):Exception(message)
