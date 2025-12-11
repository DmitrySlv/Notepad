package com.dscreate_app.notepad.data

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

object TestNotepadRepositoryImpl : INotepadRepository {

    private val testNotesList = mutableListOf<NoteEntity>().apply {
        repeat(10) {
         add(
             NoteEntity(
                 id = it,
                 title = "Note $it",
                 content = "Content $it",
                 isPinned = false,
                 updatedAt = System.currentTimeMillis()
             )
         )
        }
    }

    private val notesListFlow = MutableStateFlow<List<NoteEntity>>(testNotesList)

    override suspend fun addNote(
        title: String,
        content: String,
        isPinned: Boolean,
        updatedAt: Long,
    ) {
        notesListFlow.update { oldList ->
            val noteEntity = NoteEntity(
                id = oldList.size,
                title = title,
                content = content,
                isPinned = isPinned,
                updatedAt = updatedAt
            )
            oldList + noteEntity
        }
    }

    override suspend fun deleteNote(noteId: Int) {
        notesListFlow.update { oldList ->
            oldList.toMutableList().apply {
                removeIf {
                    it.id == noteId
                }
            }
        }
    }

    override suspend fun editNote(noteEntity: NoteEntity) {
        notesListFlow.update { oldList ->
                oldList.map {
                    if (it.id == noteEntity.id) {
                        noteEntity
                    } else {
                        it
                }
            }
        }
    }

    override suspend fun switchPinnedStatus(noteId: Int) {
        notesListFlow.update { oldList ->
                oldList.map {
                    if (it.id == noteId) {
                        it.copy(isPinned = !it.isPinned)
                    } else {
                        it
                    }
            }
        }
    }

    override suspend fun getNote(noteId: Int): NoteEntity {
        return notesListFlow.value.first { it.id == noteId }
    }

    override fun getAllNotes(): Flow<List<NoteEntity>> {
        return notesListFlow.asStateFlow()
    }

    override fun searchNotes(query: String): Flow<List<NoteEntity>> {
        return notesListFlow.map { currentList ->
            currentList.filter {
                it.title.contains(query) || it.content.contains(query)
            }
        }
    }

}