package com.example.cleanappmodule.di

import android.content.Context
import androidx.room.Room
import com.example.data.dao.NoteDao
import com.example.data.repository.NoteRepositoryImpl
import com.example.data.source.db.NoteDatabase
import com.example.domain.repository.NoteRepository
import com.example.domain.usecase.AddNoteUseCase
import com.example.domain.usecase.DeleteNoteUseCase
import com.example.domain.usecase.GetNoteUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideDatabase(@ApplicationContext context: Context): NoteDatabase
        = Room.databaseBuilder(context = context,
            klass = NoteDatabase::class.java, "note_db").build()

    @Provides
    fun provideNoteDao(db: NoteDatabase) : NoteDao = db.noteDao()

    @Provides
    fun provideNoteRepository(dao: NoteDao) : NoteRepository = NoteRepositoryImpl(dao)

    @Provides
    fun provideGetNotes(repo: NoteRepository) : GetNoteUseCase = GetNoteUseCase(repo)

    @Provides
    fun provideAddNote(repo: NoteRepository) : AddNoteUseCase = AddNoteUseCase(repo)

    @Provides
    fun provideDeleteNote(repo: NoteRepository) : DeleteNoteUseCase = DeleteNoteUseCase(repo)


}