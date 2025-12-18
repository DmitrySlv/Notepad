package com.dscreate_app.notepad.domain.repository

import com.dscreate_app.notepad.domain.entity.ContentItemEntity
import com.dscreate_app.notepad.domain.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

interface INotepadRepository {

    suspend fun addNote(
        title: String,
        content: List<ContentItemEntity>,
        isPinned: Boolean,
        updatedAt: Long,
    )

    suspend fun deleteNote(noteId: Int)

    suspend fun editNote(noteEntity: NoteEntity)

    suspend fun switchPinnedStatus(noteId: Int)

    suspend fun getNote(noteId: Int): NoteEntity

    fun getAllNotes(): Flow<List<NoteEntity>>

    fun searchNotes(query: String): Flow<List<NoteEntity>>

}