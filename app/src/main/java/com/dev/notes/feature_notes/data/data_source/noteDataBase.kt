package com.dev.notes.feature_notes.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dev.notes.feature_notes.domain.model.Note

@Database(entities = [Note::class], version = 1)

abstract class noteDataBase :RoomDatabase(){

   // abstract val  noteDao:NoteDao
    abstract fun  noteDao():NoteDao
}

//@Database(entities = [User::class], version = 1)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun userDao(): UserDao
//}