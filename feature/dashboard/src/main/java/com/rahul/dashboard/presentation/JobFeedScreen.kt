package com.rahul.dashboard.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahul.dashboard.DashboardViewModel
import com.rahul.dashboard.components.JobCard
import com.rahul.dashboard.components.SearchHeader
import com.rahul.model.JobPost
import androidx.compose.foundation.lazy.items

@Composable
fun JobFeedScreen(
    jobs: List<JobPost>,
    isScanning: Boolean,
    viewModel: DashboardViewModel
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Search Header allows refining search from this screen too
        SearchHeader(onSearch = { role, loc ->
            viewModel.findJobs(role, loc)
        })

        if (isScanning) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (jobs.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Text("No jobs found. Try adjusting filters.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(jobs) { job ->
                    JobCard(
                        job = job,
                        onApplyClick = { viewModel.markAsApplied(job) }
                    )
                }
            }
        }
    }
}