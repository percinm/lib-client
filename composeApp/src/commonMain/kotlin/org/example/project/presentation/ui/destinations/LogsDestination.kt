package org.example.project.presentation.ui.destinations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.presentation.ui.components.LogCard
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.LogVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LogsDestination(authVM: AuthVM) {

    val authUser = authVM.uiState.collectAsState().value.auth
    val logVM = koinViewModel<LogVM>()
    logVM.get(authUser!!)
    val logState = logVM.uiState.collectAsState()
    val logs = logState.value.logs

    val sortedLogs = logs?.sortedByDescending { it.logLevel }

    if (!sortedLogs.isNullOrEmpty()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(sortedLogs) { index, log ->
                LogCard(log)
            }
        }
    }
}