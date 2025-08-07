package org.example.project.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.*
import androidx.compose.ui.input.key.onKeyEvent
import org.example.project.data.models.User
import org.example.project.presentation.viewmodels.AuthVM

@Composable
fun UserCard(user: User, authVM: AuthVM) {
    var isExpanded by remember { mutableStateOf(false) }

    val cardBackgroundColor = if (user.isActive == true) {
        Color(0xFF4CAF50) // Green
    } else {
        Color(0xFF9E9E9E) // Grey
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { isExpanded = !isExpanded }
            .onKeyEvent { keyEvent ->
                // Space tuşuna basıldığında hiçbir işlem yapma
                if (keyEvent.key == Key.Spacebar) {
                    true // Olayın daha fazla işlenmesini engelle
                } else {
                    false // Diğer tuşlar için normal davranış
                }
            }
            .animateContentSize(animationSpec = tween(300)),
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.kNo, style = MaterialTheme.typography.headlineMedium)
            user.name?.let {
                Text(text = it, style = MaterialTheme.typography.titleMedium)
            }
            user.email?.let {
                Text(text = it, style = MaterialTheme.typography.titleMedium)
            }
            user.role?.name?.let {
                Text(text = it, style = MaterialTheme.typography.titleMedium)
            }

            AnimatedVisibility(visible = isExpanded) {
                Column {
                    UserDetailsCard(
                        authVM = authVM,
                        user = user
                    )
                }
            }
        }
    }
}
