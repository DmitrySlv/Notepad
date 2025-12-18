package com.dscreate_app.notepad.domain.entity

import com.dscreate_app.notepad.domain.entity.ContentItemEntity

data class NoteEntity(
    val id: Int,
    val title: String,
    val content: List<ContentItemEntity>,
    val updatedAt: Long,
    val isPinned: Boolean,
)