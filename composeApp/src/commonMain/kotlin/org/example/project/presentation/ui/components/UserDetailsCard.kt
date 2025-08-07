package org.example.project.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.models.User
import org.example.project.domain.rules.isValidKNo
import org.example.project.presentation.viewmodels.AuthVM

@Composable
fun UserDetailsCard(authVM: AuthVM, user: User) {

    val authState = authVM.uiState.collectAsState().value
    val authUser = authState.auth!!
    val isEditable = (authUser.role == User.UserRole.SUPER_USER || authUser.kNo == user.kNo)
    var kNo by remember { mutableStateOf(user.kNo) }
    var name by remember { mutableStateOf(user.name) }
    var email by remember { mutableStateOf(user.email) }
    var phone by remember { mutableStateOf(user.phone) }
    var password by remember { mutableStateOf("") }
    var role by remember { mutableStateOf(user.role) }
    var isActive by remember { mutableStateOf(user.isActive) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 800.dp)
            .verticalScroll(rememberScrollState())
            .padding(16.dp, top = 48.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = kNo,
            onValueChange = {
                if (it.all { char -> char.isDigit() })
                    kNo = it
            },
            label = { Text("ID") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = name ?: "",
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )
        TextField(
            value = email ?: "",
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = phone ?: "",
            onValueChange = {
                if (it.length <= 11 && it.all { char -> char.isDigit() })
                    phone = it
            },
            label = { Text("Phone") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        if (isEditable) {
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        }

        if (isEditable && user.kNo != authUser.kNo) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Is Active:", style = MaterialTheme.typography.bodyLarge)
                Checkbox(
                    checked = isActive!!,
                    onCheckedChange = { isChecked -> isActive = isChecked }
                )
            }
        }

        if (authUser.role == User.UserRole.SUPER_USER) {
            UserRoleDropdownMenu(
                selectedRole = role!!,
                onRoleSelected = { newRole -> role = newRole },
                modifier = Modifier.padding(vertical = 8.dp)
            )
        } else {
            TextField(
                value = role!!.name,
                onValueChange = {},
                label = { Text("Role") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                readOnly = !isEditable
            )
        }

        if (isEditable) {

            Button(
                enabled = (!(user.role == User.UserRole.VISITOR && password == "" && role != User.UserRole.VISITOR)) && isValidKNo(kNo),
                onClick = {
                    val updatedUser = User(
                        kNo = kNo,
                        name = name,
                        email = email,
                        phone = phone,
                        password = password,
                        role = role,
                        isActive = isActive
                    )
                    if (user.kNo == authUser.kNo)
                        authVM.update(updatedUser, user.kNo, authUser)
                    else
                        authVM.authUpdate(updatedUser, user.kNo, authUser)
                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
            ) {
                if (!isValidKNo(kNo)) {
                    Text(text = "Must be valid ID")
                } else if (user.role == User.UserRole.VISITOR && password == "" && role != User.UserRole.VISITOR) {
                    Text(text = "Password can't be empty!")
                } else {
                    Text(text = "Save")
                }
            }
        }
    }
}

@Composable
fun UserRoleDropdownMenu(
    selectedRole: User.UserRole,
    onRoleSelected: (User.UserRole) -> Unit,
    modifier: Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Text(
        text = "Role: ${selectedRole.name}",
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .padding(8.dp),
        style = MaterialTheme.typography.bodyLarge
    )

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false }
    ) {
        User.UserRole.entries.forEach { role ->
            DropdownMenuItem(
                text = { Text(text = role.name) },
                onClick = {
                    onRoleSelected(role)
                    expanded = false
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = true,
                colors = MenuDefaults.itemColors(),
                contentPadding = PaddingValues(16.dp)
            )
        }
    }
}