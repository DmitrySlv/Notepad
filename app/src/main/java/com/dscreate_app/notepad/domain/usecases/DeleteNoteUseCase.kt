package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.repository.INotepadRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val notepadRepository: INotepadRepository
) {

    suspend operator fun invoke(notId: Int) = notepadRepository.deleteNote(notId)
}