package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository

class EditNoteUseCase(
    private val notepadRepository: INotepadRepository
) {

  suspend operator fun invoke(note: NoteEntity) {
        notepadRepository.editNote(
            note.copy(updatedAt = System.currentTimeMillis())
        )
    }
}