package com.dscreate_app.notepad.domain.entity

data class NoteEntity(
    val id: Int,
    val title: String,
    val content: String,
    val updatedAt: Long,
    val isPinned: Boolean,
)