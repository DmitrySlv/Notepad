package com.dscreate_app.notepad.presentation

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dscreate_app.notepad.presentation.navigation.NavGraph
import com.dscreate_app.notepad.presentation.screens.creation.CreateNoteScreen
import com.dscreate_app.notepad.presentation.screens.editing.EditNoteScreen
import com.dscreate_app.notepad.presentation.screens.notes.NotesScreen
import com.dscreate_app.notepad.presentation.ui.theme.NotepadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotepadTheme {
                NavGraph()
            }
        }
    }
}