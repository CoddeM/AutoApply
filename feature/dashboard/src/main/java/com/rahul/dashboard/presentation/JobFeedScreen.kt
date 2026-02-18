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
import com.rahul.dashboard.components.SlimSearchBar
import com.rahul.model.JobPost
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.rahul.dashboard.components.SearchInputForm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobFeedScreen(
    jobs: List<JobPost>,
    isScanning: Boolean,
    viewModel: DashboardViewModel
) {
    var showSearchSheet by remember { mutableStateOf(false) }

    // We store the current search text so the Slim Bar displays it
    val activeRole by viewModel.searchRole.collectAsState()
    val activeLocation by viewModel.searchLocation.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        // 1. THE SLIM BAR (Always visible)
        SlimSearchBar(
            currentRole = activeRole,
            currentLocation = activeLocation,
            onClick = { showSearchSheet = true }
        )

        // 2. THE CONTENT
        if (isScanning) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (jobs.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("No jobs found. Tap the search bar above.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = jobs) { job ->
                    JobCard(
                        job = job,
                        onApplyClick = { viewModel.markAsApplied(job) }
                    )
                }
            }
        }
    }

    // 3. THE EXPANDABLE SHEET
    if (showSearchSheet) {
        ModalBottomSheet(onDismissRequest = { showSearchSheet = false }) {
            SearchInputForm(
                initialRole = activeRole,
                initialLocation = activeLocation,
                onSearch = { role, loc ->
                    // This now updates the ViewModel, which in turn updates the SlimSearchBar
                    viewModel.findJobs(role, loc)
                    showSearchSheet = false
                }
            )
        }
    }
}