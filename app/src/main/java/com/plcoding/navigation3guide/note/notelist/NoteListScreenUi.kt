package com.plcoding.navigation3guide.note.notelist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.plcoding.navigation3guide.note.NoteDetailViewModel
import com.plcoding.navigation3guide.note.sampleNotes
import org.koin.androidx.compose.koinViewModel


@Composable
fun NoteListScreenUi(
    onNoteClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: NoteListScreenViewModel = koinViewModel()
) {

    val notesList by viewModel.noteListStateFlow.collectAsStateWithLifecycle()

    viewModel.getNoteList()

    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
    ) {
        items(notesList) { note ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(note.color)
                    .clickable {
                        onNoteClick(note.id)
                    }
            ) {
                Text(
                    text = note.title,
                    fontSize = 18.sp
                )
                Text(
                    text = note.content,
                )
            }
        }
    }
}