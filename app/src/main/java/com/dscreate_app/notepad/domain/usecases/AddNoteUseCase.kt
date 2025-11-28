package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository

class AddNoteUseCase(
    private val notepadRepository: INotepadRepository
) {

    operator fun invoke(note: NoteEntity) = notepadRepository.addNote(note)
}