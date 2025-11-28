package com.dscreate_app.notepad.domain.repository

import com.dscreate_app.notepad.domain.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

interface INotepadRepository {

    fun addNote(noteEntity: NoteEntity)

    fun deleteNote(noteId: Int)

    fun editNote(noteEntity: NoteEntity)

    fun switchPinnedStatus(noteId: Int)

    fun getNote(noteId: Int): NoteEntity

    fun getAllNotes(): Flow<List<NoteEntity>>

    fun searchNotes(query: String): Flow<List<NoteEntity>>

}