package com.dscreate_app.notepad.data.database

import com.dscreate_app.notepad.data.ImageFileManager
import com.dscreate_app.notepad.data.database.models.NoteDbModel
import com.dscreate_app.notepad.data.mapper.toContentItemDbModels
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
    private val imageFileManager: ImageFileManager,
) : INotepadRepository {

    override suspend fun addNote(
        title: String,
        content: List<ContentItemEntity>,
        isPinned: Boolean,
        updatedAt: Long,
    ) {
        val processedContent = content.processForStorage()
        val noteDbModel = NoteDbModel(
            id = 0,
            title = title,
            updatedAt = updatedAt,
            isPinned = isPinned
        )
        val noteId =  notepadDao.addNote(noteDbModel).toInt()
        val contentItems = processedContent.toContentItemDbModels(noteId)
        notepadDao.addNoteContent(contentItems)
    }

    override suspend fun deleteNote(noteId: Int) {
        val note = notepadDao.getNote(noteId).toEntity()
        notepadDao.deleteNote(noteId)

        note.content.filterIsInstance<ContentItemEntity.Image>()
            .map { it.url }
            .forEach {
                imageFileManager.deleteImage(it)
        }
    }

    override suspend fun editNote(noteEntity: NoteEntity) {
        val oldNote = notepadDao.getNote(noteEntity.id).toEntity()

        val oldUrls = oldNote.content.filterIsInstance<ContentItemEntity.Image>().map { it.url }
        val newUrls = noteEntity.content.filterIsInstance<ContentItemEntity.Image>().map { it.url }
        val removedUrls = oldUrls - newUrls

        removedUrls.forEach {
            imageFileManager.deleteImage(it)
        }

        val processedContent = noteEntity.content.processForStorage()
        val processedNote = noteEntity.copy(content = processedContent)

        notepadDao.addNote(processedNote.toNoteDbModel())
        notepadDao.deleteNoteContent(noteEntity.id)
        notepadDao.addNoteContent(processedContent.toContentItemDbModels(noteEntity.id))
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

    private suspend fun List<ContentItemEntity>.processForStorage(): List<ContentItemEntity> {
        return map { contentItem ->
            when (contentItem) {
                is ContentItemEntity.Image -> {
                    if (imageFileManager.isInternal(contentItem.url)) {
                        contentItem
                    } else {
                        val internalPath = imageFileManager.copyImageToInternalStorage(contentItem.url)
                        ContentItemEntity.Image(internalPath)
                    }
                }

                is ContentItemEntity.Text -> contentItem
            }
        }
    }
}