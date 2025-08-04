package com.example.cleanappmodule.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cleanappmodule.viewmodel.NotesViewModel
import com.example.domain.model.Note

@Composable
fun NotesScreen(viewModel: NotesViewModel = hiltViewModel()) {
    val notes = viewModel.notes

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = {
            val newNote = Note(
                title = "Title ${System.currentTimeMillis()}",
                content = "This is a sample code",
                timestamp = System.currentTimeMillis()
            )
            viewModel.add(newNote)
        }) {
            Text("Add Note")
        }

        LazyColumn {
            items(notes) {
                note ->
                    NoteItem(note = note,
                        onDelete = {
                            viewModel.delete(note)
                        })
            }
        }
    }
}

