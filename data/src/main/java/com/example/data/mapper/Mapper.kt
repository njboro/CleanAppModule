package com.example.data.mapper

import com.example.data.model.NoteEntity
import com.example.domain.model.Note

fun NoteEntity.toDomain(): Note = Note(id, title, content, timestamp)
fun Note.toEntity(): NoteEntity = NoteEntity(id, title, content, timestamp)