package org.example.project.presentation.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.window.core.layout.WindowWidthSizeClass
import org.example.project.data.models.User
import org.example.project.presentation.ui.destinations.AddDestination
import org.example.project.presentation.ui.destinations.BooksDestination
import org.example.project.presentation.ui.destinations.LogsDestination
import org.example.project.presentation.ui.destinations.ProfileDestination
import org.example.project.presentation.ui.destinations.ReservationsDestination
import org.example.project.presentation.ui.destinations.UsersDestination
import org.example.project.presentation.viewmodels.AuthVM

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    BOOKS("Books", Icons.Default.Home, "Books"),
    USERS("Users", Icons.Default.Person, "Users"),
    ADD("Add", Icons.Default.Add, "Add"),
    RESERVATIONS("Reservations", Icons.Default.Check, "Reservations"),
    PROFILE("Profile", Icons.Default.AccountBox, "Profile"),
    LOGS("Logs", Icons.Filled.Warning, "Logs")
}

@Composable
fun BottomBar(authVM: AuthVM) {

    val authState = authVM.uiState.collectAsState().value
    val authUser = authState.auth
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.BOOKS) }

    val adaptiveInfo = currentWindowAdaptiveInfo()
    with(adaptiveInfo) {
        if (windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED)
            NavigationSuiteType.NavigationDrawer
        else
            NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(adaptiveInfo)
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { item ->

                if (!(authUser!!.role == User.UserRole.VISITOR && (item.label == "Users" || item.label == "Add"))) {

                    if (item.label == "Logs" && authUser.role == User.UserRole.SUPER_USER) {
                        item(
                            icon = {
                                Icon(
                                    item.icon,
                                    contentDescription = item.contentDescription
                                )
                            },
                            label = { Text(item.label) },
                            selected = item == currentDestination,
                            onClick = { currentDestination = item }
                        )
                    } else if (item.label != "Logs") {
                        item(
                            icon = {
                                Icon(
                                    item.icon,
                                    contentDescription = item.contentDescription
                                )
                            },
                            label = { Text(item.label) },
                            selected = item == currentDestination,
                            onClick = { currentDestination = item }
                        )
                    }
                }
            }
        }
    ) {
        when (currentDestination) {
            AppDestinations.BOOKS -> BooksDestination(authVM)
            AppDestinations.USERS -> UsersDestination(authVM)
            AppDestinations.ADD -> AddDestination(authVM)
            AppDestinations.RESERVATIONS -> ReservationsDestination(authVM)
            AppDestinations.PROFILE -> ProfileDestination(authVM)
            AppDestinations.LOGS -> LogsDestination(authVM)
        }
    }
}