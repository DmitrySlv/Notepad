package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import javax.inject.Inject

class EditNoteUseCase @Inject constructor(
    private val notepadRepository: INotepadRepository
) {

  suspend operator fun invoke(note: NoteEntity) {
        notepadRepository.editNote(
            note.copy(updatedAt = System.currentTimeMillis())
        )
    }
}