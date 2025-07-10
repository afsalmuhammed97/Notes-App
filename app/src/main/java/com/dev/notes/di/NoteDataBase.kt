package com.dev.notes.di

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dev.notes.feature_notes.data.data_source.NoteDao
import com.dev.notes.feature_notes.domain.model.Note

@Database(entities = [Note::class], version = 1)
abstract class NoteDataBase:RoomDatabase() {

    abstract val noteDao:NoteDao

    companion object{
        const val DATABASE_NAME="notes_db"
    }
}