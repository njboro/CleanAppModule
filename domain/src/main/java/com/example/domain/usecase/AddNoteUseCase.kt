package com.example.domain.usecase

import com.example.domain.model.Note
import com.example.domain.repository.NoteRepository

class AddNoteUseCase(private val repo: NoteRepository) {
    suspend operator fun invoke(note: Note) = repo.insertNote(note)
}