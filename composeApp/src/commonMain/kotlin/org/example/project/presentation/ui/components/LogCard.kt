package org.example.project.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import org.example.project.data.models.Log

@Composable
fun LogCard(log: Log) {

    val cardBackgroundColor = if (log.logLevel == "INFO") {
        Color(0xFF4CAF50) // Green
    } else {
        Color(0xFFF44336)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = log.logLevel, style = MaterialTheme.typography.headlineMedium)
            Text(text = log.userKNo.toString(), style = MaterialTheme.typography.titleMedium)
            Text(text = log.method, style = MaterialTheme.typography.titleMedium)
            Text(text = log.timestamp.format(LocalDateTime.Format {
                dayOfMonth(); char('.'); monthNumber(); char('.'); year()
                char(' '); hour(); char(':'); minute(); char(':'); second()
            }), style = MaterialTheme.typography.titleMedium)
            Text(text = log.status, style = MaterialTheme.typography.titleMedium)
            Text(text = log.path, style = MaterialTheme.typography.titleMedium)
        }
    }
}
