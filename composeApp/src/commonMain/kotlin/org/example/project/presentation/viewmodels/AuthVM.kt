package org.example.project.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.call.body
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.models.User
import org.example.project.domain.usecases.userusecases.AuthUpdateUser
import org.example.project.domain.usecases.userusecases.GetUserDetails
import org.example.project.domain.usecases.userusecases.GetUsers
import org.example.project.domain.usecases.userusecases.Login
import org.example.project.domain.usecases.userusecases.Logout
import org.example.project.domain.usecases.userusecases.RegisterUser
import org.example.project.domain.usecases.userusecases.UpdateUser

data class AuthUIState(val auth: User?, val status: String?, val users: List<User>?, val profile: User?)

class AuthVM(
    private val login: Login,
    private val registerUser: RegisterUser,
    private val logout: Logout,
    private val getUsers: GetUsers,
    private val getUser: GetUserDetails,
    private val updateUser: UpdateUser,
    private val authUpdateUser: AuthUpdateUser
): ViewModel() {

    private val _uiState = MutableStateFlow(AuthUIState(
        auth = null,
        status = null,
        users = null,
        profile = null
    ))
    val uiState = _uiState.asStateFlow()

    fun logIn(user: User, authUser: User) {
        viewModelScope.launch {
            val resStatus = login(user, authUser)
            _uiState.update { it.copy(status = resStatus.bodyAsText()) }
            if (resStatus.status == HttpStatusCode.Accepted){
                val auth: User = resStatus.body()
                _uiState.update {
                    it.copy(auth = User(
                        kNo = auth.kNo,
                        name = auth.name,
                        email = auth.email,
                        phone = auth.phone,
                        password = authUser.password,
                        role = auth.role,
                        isActive = auth.isActive
                    ))
                }
            }
        }
    }

    fun register(user: User, authUser: User) {
        viewModelScope.launch {
            val resStatus = registerUser(user, authUser)
            _uiState.update { it.copy(status = resStatus.bodyAsText()) }
            if (resStatus.status == HttpStatusCode.Created) {
                _uiState.update {
                    it.copy(auth = User(kNo = user.kNo, role = User.UserRole.VISITOR))
                }
            }
        }
    }

    fun getout(authUser: User) {
        viewModelScope.launch {
            val resStatus = logout(authUser)
            _uiState.update {
                it.copy(
                    auth = null,
                    status = resStatus.bodyAsText(),
                    users = null,
                    profile = null
                )
            }
        }
    }

    fun getAll(authUser: User){
        viewModelScope.launch {
            val data = getUsers(authUser)
            _uiState.update {
                it.copy(users = data)
            }
        }
    }

    fun getProfile(authUser: User){
        viewModelScope.launch {
            val data = getUser(authUser.kNo, authUser)
            _uiState.update {
                it.copy(profile = data)
            }
        }
    }

    fun update(user: User, kNo: String, authUser: User) {
        viewModelScope.launch {
             updateUser(
                user = user,
                kNo = kNo,
                authUser = authUser
            )
        }
    }

    fun authUpdate(user: User, kNo: String, authUser: User) {
        viewModelScope.launch {
            val resStatus = authUpdateUser(
                user = user,
                kNo = kNo,
                authUser = authUser
            )
            if (resStatus.status == HttpStatusCode.OK && authUser.role == User.UserRole.SUPER_USER)
                getAll(uiState.value.auth!!)
        }
    }
}