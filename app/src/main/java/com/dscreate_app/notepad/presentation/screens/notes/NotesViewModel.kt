@file:OptIn(ExperimentalCoroutinesApi::class)

package com.dscreate_app.notepad.presentation.screens.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dscreate_app.notepad.data.TestNotepadRepositoryImpl
import com.dscreate_app.notepad.domain.entity.NoteEntity
import com.dscreate_app.notepad.domain.usecases.AddNoteUseCase
import com.dscreate_app.notepad.domain.usecases.DeleteNoteUseCase
import com.dscreate_app.notepad.domain.usecases.EditNoteUseCase
import com.dscreate_app.notepad.domain.usecases.GetAllNotesUseCase
import com.dscreate_app.notepad.domain.usecases.GetNoteUseCase
import com.dscreate_app.notepad.domain.usecases.SearchNotesUseCase
import com.dscreate_app.notepad.domain.usecases.SwitchPinnedStatusUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotesViewModel : ViewModel() {

    private val repository = TestNotepadRepositoryImpl

    private val addNoteUseCase = AddNoteUseCase(repository)
    private val editNoteUseCase = EditNoteUseCase(repository)
    private val deleteNoteUseCase = DeleteNoteUseCase(repository)
    private val getAllNotesUseCase = GetAllNotesUseCase(repository)
    private val getNoteUseCase = GetNoteUseCase(repository)
    private val searchNotesUseCase = SearchNotesUseCase(repository)
    private val switchPinnedStatusUseCase = SwitchPinnedStatusUseCase(repository)

    private val query = MutableStateFlow("")

    private val _state = MutableStateFlow(NotesScreenState())
    val state = _state.asStateFlow()

    init {
            addSomeNotes()

            query
                .onEach { input ->
                    _state.update { it.copy(query = input) }
                }
                .flatMapLatest { query ->
                    if (query.isBlank()) {
                        getAllNotesUseCase()
                    } else {
                        searchNotesUseCase(query)
                    }
                }
                .onEach { noteList ->
                    val pinnedNotes = noteList.filter { it.isPinned }
                    val otherNotes = noteList.filter { !it.isPinned }
                    _state.update {
                        it.copy(
                            pinnedNotes = pinnedNotes,
                            otherNotes = otherNotes
                        )
                    }
                }
                .launchIn(viewModelScope)
    }

    //TODO: функция для проверки, не забыть удалить.
    private fun addSomeNotes() {
        viewModelScope.launch {
            repeat(10000) {
                addNoteUseCase(title = "Title №$it", content = "Content №$it")
            }
        }
    }

    fun processCommand(command: NotesCommand) {
        viewModelScope.launch {
            when (command) {
                is NotesCommand.DeleteNote -> {
                    deleteNoteUseCase(command.noteId)
                }

                is NotesCommand.EditNote -> {
                    val note = getNoteUseCase(command.note.id)
                    val title = note.title
                    editNoteUseCase(note.copy(title = "$title edited"))
                }

                is NotesCommand.InputSearchQuery -> {
                    query.update { command.query.trim() }
                }

                is NotesCommand.SwitchPinnedStatus -> {
                    switchPinnedStatusUseCase(command.noteId)
                }
            }
        }
    }
}

sealed interface NotesCommand {

    data class InputSearchQuery(val query: String) : NotesCommand

    data class SwitchPinnedStatus(val noteId: Int) : NotesCommand

    //Temp

    data class DeleteNote(val noteId: Int) : NotesCommand

    data class EditNote(val note: NoteEntity) : NotesCommand

}

data class NotesScreenState(
    val query: String = "",
    val pinnedNotes: List<NoteEntity> = emptyList(),
    val otherNotes: List<NoteEntity> = emptyList(),
)