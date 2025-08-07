package org.example.project.presentation.ui.destinations

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.presentation.ui.components.UserDetailsCard
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.example.project.presentation.viewmodels.LogVM
import org.example.project.presentation.viewmodels.ReservationVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileDestination(authVM: AuthVM) {

    val authState = authVM.uiState.collectAsState().value
    val authUser = authState.auth
    val bookVM = koinViewModel<BookVM>()
    val reservation = koinViewModel<ReservationVM>()
    val logVm = koinViewModel<LogVM>()
    authVM.getProfile(authUser!!)
    authState.profile?.let {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            UserDetailsCard(
                authVM = authVM,
                user = it
            )

            IconButton(
                onClick = {
                    bookVM.logoutBook()
                    reservation.logoutRes()
                    logVm.logoutlog()
                    authVM.getout(authUser)
                          },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = "Logout"
                )
            }
        }
    }
}
