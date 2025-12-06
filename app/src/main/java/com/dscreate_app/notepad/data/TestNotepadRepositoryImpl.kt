package com.dscreate_app.notepad.data

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import kotlinx.coroutines.flow.Flow

object TestNotepadRepositoryImpl : INotepadRepository {

    override fun addNote(noteEntity: NoteEntity) {
        TODO("Not yet implemented")
    }

    override fun deleteNote(noteId: Int) {
        TODO("Not yet implemented")
    }

    override fun editNote(noteEntity: NoteEntity) {
        TODO("Not yet implemented")
    }

    override fun switchPinnedStatus(noteId: Int) {
        TODO("Not yet implemented")
    }

    override fun getNote(noteId: Int): NoteEntity {
        TODO("Not yet implemented")
    }

    override fun getAllNotes(): Flow<List<NoteEntity>> {
        TODO("Not yet implemented")
    }

    override fun searchNotes(query: String): Flow<List<NoteEntity>> {
        TODO("Not yet implemented")
    }

}