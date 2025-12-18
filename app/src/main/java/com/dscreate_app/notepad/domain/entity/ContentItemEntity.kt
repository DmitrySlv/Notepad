package com.dscreate_app.notepad.domain.entity

sealed interface ContentItemEntity {
    data class Text(val content: String): ContentItemEntity
    data class Image(val url: String): ContentItemEntity
}