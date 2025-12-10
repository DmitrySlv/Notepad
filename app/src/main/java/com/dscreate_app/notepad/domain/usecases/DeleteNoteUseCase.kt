package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.repository.INotepadRepository

class DeleteNoteUseCase(
    private val notepadRepository: INotepadRepository
) {

    suspend operator fun invoke(notId: Int) = notepadRepository.deleteNote(notId)
}