package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import org.example.project.presentation.ui.AuthPage
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.core.context.startKoin

@Composable
@Preview
fun App() {

    startKoin {
        modules(getSharedModules())
    }
    MaterialTheme {
        AuthPage()
    }
}

