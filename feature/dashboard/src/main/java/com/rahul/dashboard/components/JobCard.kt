package com.rahul.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rahul.model.JobPost

@Composable
fun JobCard(
    job: JobPost,
    onAutomateClick: () -> Unit = {},
    onApplyClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = job.company,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = job.location,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Primary Action: Automation
                Button(
                    onClick = onAutomateClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Automate")
                }

                // Secondary Action: Just save to DB
                OutlinedButton(
                    onClick = onApplyClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Applied")
                }
            }
        }
    }
}