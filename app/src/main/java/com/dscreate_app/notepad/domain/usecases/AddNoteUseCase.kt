package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.repository.INotepadRepository

class AddNoteUseCase(
    private val notepadRepository: INotepadRepository,
) {

    operator fun invoke(
        title: String,
        content: String,
    ) = notepadRepository.addNote(title, content)
}