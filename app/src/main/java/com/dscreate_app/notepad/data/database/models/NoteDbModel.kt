package com.dscreate_app.notepad.data.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("notes")
data class NoteDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val title: String,
    val content: String,
    val updatedAt: Long,
    val isPinned: Boolean
)