package com.dscreate_app.notepad.domain.usecases

import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchNotesUseCase @Inject constructor(
    private val notepadRepository: INotepadRepository
) {

    operator fun invoke(query: String): Flow<List<NoteEntity>> = notepadRepository.searchNotes(query)
}