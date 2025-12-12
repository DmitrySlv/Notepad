package com.dscreate_app.notepad.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dscreate_app.notepad.presentation.navigation.CustomNavGraph
import com.dscreate_app.notepad.presentation.navigation.NavGraph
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