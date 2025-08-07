package org.example.project.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.models.Log
import org.example.project.data.models.User
import org.example.project.domain.usecases.logusecase.GetLogs

data class LogUIState(val logs: List<Log>?)

class LogVM(private val getLogs: GetLogs): ViewModel() {

    private val _uiState = MutableStateFlow(LogUIState(logs = emptyList()))
    val uiState = _uiState.asStateFlow()

    fun get(authUser: User) {
        viewModelScope.launch {
            val data = getLogs(authUser)
            _uiState.update { it.copy(logs = data) }
        }
    }

    fun logoutlog() {
        _uiState.update { it.copy(logs = null) }
    }
}