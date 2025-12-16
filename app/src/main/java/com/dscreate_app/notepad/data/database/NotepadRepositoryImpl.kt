package com.dscreate_app.notepad.data.database

import android.content.Context
import com.dscreate_app.notepad.data.mapper.toDbModel
import com.dscreate_app.notepad.data.mapper.toEntity
import com.dscreate_app.notepad.data.mapper.toEntityList
import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotepadRepositoryImpl private constructor(
    context: Context,
) : INotepadRepository {

    private val notepadDatabase = NotepadDatabase.getInstance(context)
    private val notepadDao = notepadDatabase.notepadDao()

    override suspend fun addNote(
        title: String,
        content: String,
        isPinned: Boolean,
        updatedAt: Long,
    ) {
        val noteDbModel = NoteDbModel(
            id = 0,
            title = title,
            content = content,
            isPinned = isPinned,
            updatedAt = updatedAt
        )
        notepadDao.addNote(noteDbModel)
    }

    override suspend fun deleteNote(noteId: Int) {
        notepadDao.deleteNote(noteId)
    }

    override suspend fun editNote(noteEntity: NoteEntity) {
        notepadDao.addNote(noteEntity.toDbModel())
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

    companion object {

        private var instance: NotepadRepositoryImpl? = null
        private val LOCK = Any()

        fun getInstance(context: Context): NotepadRepositoryImpl {
            instance?.let { return it }

            synchronized(LOCK) {
                instance?.let { return it }
                return NotepadRepositoryImpl(context).also { instance = it }
            }
        }
    }
}