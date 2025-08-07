package org.example.project.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import org.example.project.data.models.User
import org.example.project.domain.rules.isValidKNo
import org.example.project.presentation.viewmodels.AuthVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AuthPage() {

    val authVM = koinViewModel<AuthVM>()
    val authState = authVM.uiState.collectAsState().value

    var kNo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isAuthorized by remember { mutableStateOf(false) }
    var isRegistering by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            if (authState.auth == null) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedTextField(
                        value = kNo,
                        onValueChange = {
                            if (it.length <= 11 && it.all { char -> char.isDigit() })
                                kNo = it
                        },
                        label = { Text("Kimlik numarası") },
                        isError = !isValidKNo(kNo),
                        modifier = Modifier.fillMaxWidth(0.8f),
                        supportingText = {
                            if (kNo.length <= 10)
                                Text("Kimlik numarası 11 hane olmalı")
                        }
                    )

                    Text(
                        text = if (!isAuthorized) "Authorized Login" else "Visitor Login",
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .clickable {
                                isAuthorized = !isAuthorized
                                isRegistering = false
                                password = ""
                            },
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (isAuthorized && !isRegistering) {
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth(0.8f),
                            visualTransformation = PasswordVisualTransformation()
                        )
                    }

                    Button(
                        enabled = isValidKNo(kNo),
                        onClick = {
                            val user = User(kNo = kNo, password = password)
                            if (isRegistering)
                                authVM.register(user, user)
                            else
                                authVM.logIn(user, user)
                            password = ""
                            isAuthorized = true
                        },
                        modifier = Modifier.fillMaxWidth(0.8f)
                    ) {
                        BasicText(if (isRegistering) "Register" else "Login")
                    }
                    if (authState.status != null) {
                        Text(
                            text = authState.status.toString(),
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Text(
                        text = if (isRegistering) "Already registered?" else "Not registered yet?",
                        color = Color.Gray,
                        modifier = Modifier
                            .padding(top = 16.dp)
                            .clickable {
                                isRegistering = !isRegistering
                                isAuthorized = false
                                password = ""
                            },
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            } else
                BottomBar(authVM)
        }
    }
}
