package com.rahul.dashboard.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rahul.dashboard.DashboardViewModel
import com.rahul.database.entity.AppliedJobEntity
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(viewModel: DashboardViewModel) {
    val appliedJobs by viewModel.appliedJobs.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Application History",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.primary
        )

        if (appliedJobs.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("You haven't marked any jobs as applied yet.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = appliedJobs) { job ->
                    AppliedJobCard(job)
                }
            }
        }
    }
}

@Composable
fun AppliedJobCard(job: AppliedJobEntity) {
    val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(job.appliedDate))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = job.title, fontWeight = FontWeight.Bold)
            Text(text = job.company, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Status: Applied on $date", style = MaterialTheme.typography.labelSmall)
        }
    }
}