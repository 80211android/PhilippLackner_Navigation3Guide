package com.plcoding.navigation3guide.di

import com.plcoding.navigation3guide.note.NoteDetailViewModel
import com.plcoding.navigation3guide.note.notelist.NoteListScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::NoteDetailViewModel)

    viewModelOf(::NoteListScreenViewModel)
}