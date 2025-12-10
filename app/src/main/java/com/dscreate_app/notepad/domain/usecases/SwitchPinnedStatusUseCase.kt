package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.repository.INotepadRepository

class SwitchPinnedStatusUseCase(
    private val notepadRepository: INotepadRepository
) {

   suspend operator fun invoke(noteId: Int) = notepadRepository.switchPinnedStatus(noteId)
}