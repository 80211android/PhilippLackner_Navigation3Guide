package com.plcoding.navigation3guide.note.notelist

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.plcoding.navigation3guide.note.Note
import com.plcoding.navigation3guide.note.oneNote
import com.plcoding.navigation3guide.note.sampleNotes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NoteListScreenViewModel(val notes: List<Note>): ViewModel() {

    private val _noteListState: MutableStateFlow<List<Note>> = MutableStateFlow<List<Note>>(listOf(
        oneNote
    ))

    val noteListStateFlow = _noteListState.asStateFlow()


    fun getNoteList() {
        _noteListState.value = notes
    }
}