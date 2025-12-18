package com.dscreate_app.notepad.data.database

import com.dscreate_app.notepad.data.mapper.toEntity
import com.dscreate_app.notepad.data.mapper.toEntityList
import com.dscreate_app.notepad.data.mapper.toNoteDbModel
import com.dscreate_app.notepad.domain.entity.ContentItemEntity
import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NotepadRepositoryImpl @Inject constructor(
    private val notepadDao: NotepadDao,
) : INotepadRepository {

    override suspend fun addNote(
        title: String,
        content: List<ContentItemEntity>,
        isPinned: Boolean,
        updatedAt: Long,
    ) {
        val noteEntity = NoteEntity(
            id = 0,
            title = title,
            content = content,
            isPinned = isPinned,
            updatedAt = updatedAt
        )
        val noteDbModel = noteEntity.toNoteDbModel()
        notepadDao.addNote(noteDbModel)
    }

    override suspend fun deleteNote(noteId: Int) {
        notepadDao.deleteNote(noteId)
    }

    override suspend fun editNote(noteEntity: NoteEntity) {
        notepadDao.addNote(noteEntity.toNoteDbModel())
    }

    override suspend fun switchPinnedStatus(noteId: Int) {
        notepadDao.switchPinnedStatus(noteId)
    }

    override suspend fun getNote(noteId: Int): NoteEntity {
        return notepadDao.getNote(noteId).toEntity()
    }

    override fun getAllNotes(): Flow<List<NoteEntity>> {
        return notepadDao.getAllNotes().map { it.toEntityList() }
    }

    override fun searchNotes(query: String): Flow<List<NoteEntity>> {
        return notepadDao.searchNotes(query).map { it.toEntityList() }
    }
}