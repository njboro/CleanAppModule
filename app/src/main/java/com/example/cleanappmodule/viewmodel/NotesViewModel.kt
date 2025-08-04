package com.example.cleanappmodule.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Note
import com.example.domain.usecase.AddNoteUseCase
import com.example.domain.usecase.DeleteNoteUseCase
import com.example.domain.usecase.GetNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotes: GetNoteUseCase,
    private val addNote: AddNoteUseCase,
    private val deleteNote: DeleteNoteUseCase
) : ViewModel() {

    var notes by mutableStateOf<List<Note>>(emptyList())
        private set

    init {
        viewModelScope.launch {
            getNotes().collect { notes = it }
        }
    }

    fun add(note: Note) = viewModelScope.launch { addNote(note) }

    fun delete(note: Note) = viewModelScope.launch { deleteNote(note) }

}