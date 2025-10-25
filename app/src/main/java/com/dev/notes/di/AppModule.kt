package com.dev.notes.di

import android.app.Application
import androidx.room.Room
import com.dev.notes.feature_notes.data.repository.NoteRepositoryImpl
import com.dev.notes.feature_notes.domain.repository.NoteRepository
import com.dev.notes.feature_notes.domain.use_case.AddNote
import com.dev.notes.feature_notes.domain.use_case.DeleteNote
import com.dev.notes.feature_notes.domain.use_case.GetNote
import com.dev.notes.feature_notes.domain.use_case.GetNotes
import com.dev.notes.feature_notes.domain.use_case.NotesUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object AppModule {

    @Provides
    @Singleton
    fun provideNoteDataBase(app:Application):NoteDataBase{
        return Room.databaseBuilder(app,NoteDataBase::class.java,NoteDataBase.DATABASE_NAME).build()
    }


    @Provides
    @Singleton
    fun provideNoteRepository(db:NoteDataBase):NoteRepository{
        return NoteRepositoryImpl(db.noteDao )
    }


    @Provides
    @Singleton
    fun provideUseCases(repository: NoteRepository):NotesUseCases{
        return NotesUseCases(
            getNotes = GetNotes(repository)
            , deleteNote = DeleteNote(repository),
            addNote = AddNote(repository),
            getNote = GetNote(repository) )
    }
}