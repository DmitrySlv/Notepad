package com.dscreate_app.notepad.data.mapper

import com.dscreate_app.notepad.data.database.NoteDbModel
import com.dscreate_app.notepad.domain.entity.NoteEntity

fun NoteEntity.toDbModel(): NoteDbModel {
    return NoteDbModel(
        id = id,
        title = title,
        content = content,
        updatedAt = updatedAt,
        isPinned = isPinned
    )
}

fun NoteDbModel.toEntity(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        content = content,
        updatedAt = updatedAt,
        isPinned = isPinned
    )
}

fun List<NoteDbModel>.toEntityList(): List<NoteEntity> {
    return map { it.toEntity() }
}