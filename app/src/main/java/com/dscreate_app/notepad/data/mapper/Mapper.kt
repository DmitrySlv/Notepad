package com.dscreate_app.notepad.data.mapper

import com.dscreate_app.notepad.data.database.models.ContentItemDbModel
import com.dscreate_app.notepad.data.database.models.NoteDbModel
import com.dscreate_app.notepad.domain.entity.ContentItemEntity
import com.dscreate_app.notepad.domain.entity.NoteEntity
import kotlinx.serialization.json.Json

fun NoteEntity.toNoteDbModel(): NoteDbModel {
    val contentAsString = Json.encodeToString(content.toContentItemDbModels())

    return NoteDbModel(
        id = id,
        title = title,
        content = contentAsString,
        updatedAt = updatedAt,
        isPinned = isPinned
    )
}

fun List<ContentItemEntity>.toContentItemDbModels(): List<ContentItemDbModel> {
    return map { contentItemEntity ->
        when (contentItemEntity) {
            is ContentItemEntity.Text -> ContentItemDbModel.Text(contentItemEntity.content)
            is ContentItemEntity.Image -> ContentItemDbModel.Image(contentItemEntity.url)
        }
    }
}

fun List<ContentItemDbModel>.toContentItemEntities(): List<ContentItemEntity> {
    return map { contentItemDbModel ->
        when (contentItemDbModel) {
            is ContentItemDbModel.Text -> ContentItemEntity.Text(contentItemDbModel.content)
            is ContentItemDbModel.Image -> ContentItemEntity.Image(contentItemDbModel.url)
        }
    }
}

fun NoteDbModel.toEntity(): NoteEntity {
    val contentItemDbModels = Json.decodeFromString<List<ContentItemDbModel>>(content).toContentItemEntities()

    return NoteEntity(
        id = id,
        title = title,
        content = contentItemDbModels,
        updatedAt = updatedAt,
        isPinned = isPinned
    )
}

fun List<NoteDbModel>.toEntityList(): List<NoteEntity> {
    return map { it.toEntity() }
}