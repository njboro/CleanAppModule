package com.example.domain.usecase

import com.example.domain.model.Note
import com.example.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNoteUseCase(private val repo: NoteRepository) {
    operator fun invoke(): Flow<List<Note>> = repo.getNotes()
}