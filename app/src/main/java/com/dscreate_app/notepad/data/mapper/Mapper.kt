package com.dscreate_app.notepad.data.mapper

import com.dscreate_app.notepad.data.database.models.ContentItemDbModel
import com.dscreate_app.notepad.data.database.models.ContentType
import com.dscreate_app.notepad.data.database.models.NoteDbModel
import com.dscreate_app.notepad.data.database.models.NoteWithContentDbModel
import com.dscreate_app.notepad.domain.entity.ContentItemEntity
import com.dscreate_app.notepad.domain.entity.NoteEntity

fun NoteEntity.toNoteDbModel(): NoteDbModel {
    return NoteDbModel(
        id = id,
        title = title,
        updatedAt = updatedAt,
        isPinned = isPinned
    )
}

fun List<ContentItemEntity>.toContentItemDbModels(noteId: Int): List<ContentItemDbModel> {
    return mapIndexed { index, contentItemEntity ->

        when(contentItemEntity) {

            is ContentItemEntity.Text -> {
                ContentItemDbModel(
                    noteId = noteId,
                    contentType = ContentType.TEXT,
                    content = contentItemEntity.content,
                    order = index
                )
            }
            is ContentItemEntity.Image -> {
                ContentItemDbModel(
                    noteId = noteId,
                    contentType = ContentType.IMAGE,
                    content = contentItemEntity.url,
                    order = index
                )
            }
        }
    }
}

fun List<ContentItemDbModel>.toContentItemEntities(): List<ContentItemEntity> {
    return map { contentItemDbModel ->
        when(contentItemDbModel.contentType) {
            ContentType.TEXT -> {
                ContentItemEntity.Text(content = contentItemDbModel.content)
            }
            ContentType.IMAGE -> {
                ContentItemEntity.Image(url = contentItemDbModel.content)
            }
        }
    }
}

fun NoteWithContentDbModel.toEntity(): NoteEntity {
    return NoteEntity(
        id = noteDbModel.id,
        title = noteDbModel.title,
        content = content.toContentItemEntities(),
        updatedAt = noteDbModel.updatedAt,
        isPinned = noteDbModel.isPinned
    )
}

fun List<NoteWithContentDbModel>.toEntityList(): List<NoteEntity> {
    return map { it.toEntity() }
}