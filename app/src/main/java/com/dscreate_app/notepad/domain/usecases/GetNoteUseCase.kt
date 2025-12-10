package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository

class GetNoteUseCase(
    private val notepadRepository: INotepadRepository
) {

   suspend operator fun invoke(noteId: Int): NoteEntity = notepadRepository.getNote(noteId)
}