package com.rahul.dashboard.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rahul.dashboard.DashboardViewModel
import com.rahul.dashboard.components.JobCard
import com.rahul.dashboard.components.SlimSearchBar
import com.rahul.dashboard.components.SearchInputForm
import com.rahul.model.JobPost

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobFeedScreen(
    jobs: List<JobPost>,
    isScanning: Boolean,
    viewModel: DashboardViewModel
) {
    var showSearchSheet by remember { mutableStateOf(false) }

    // State from ViewModel
    val activeRole by viewModel.searchRole.collectAsState()
    val activeLocation by viewModel.searchLocation.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow, // Slight grey background
        topBar = {
            // The Search Bar sits at the top
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(top = 8.dp, bottom = 4.dp)
            ) {
                SlimSearchBar(
                    currentRole = activeRole,
                    currentLocation = activeLocation,
                    onClick = { showSearchSheet = true }
                )
            }
        }
    ) { paddingValues ->

        // AnimatedContent handles the switch between Loading, Empty, and List smoothly
        AnimatedContent(
            targetState = when {
                isScanning -> FeedState.Loading
                jobs.isEmpty() -> FeedState.Empty
                else -> FeedState.Content
            },
            transitionSpec = {
                fadeIn(animationSpec = tween(300)) togetherWith
                        fadeOut(animationSpec = tween(300))
            },
            label = "FeedTransition",
            modifier = Modifier.padding(paddingValues)
        ) { targetState ->
            when (targetState) {
                FeedState.Loading -> {
                    LoadingView()
                }
                FeedState.Empty -> {
                    EmptyStateView(
                        onModifySearch = { showSearchSheet = true }
                    )
                }
                FeedState.Content -> {
                    JobListView(
                        jobs = jobs,
                        onApply = { job -> viewModel.markAsApplied(job) },
                        onAutomate = { /* Handle Automate logic */ }
                    )
                }
            }
        }
    }

    // 3. THE EXPANDABLE SHEET
    if (showSearchSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSearchSheet = false },
            containerColor = MaterialTheme.colorScheme.surface,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            SearchInputForm(
                initialRole = activeRole,
                initialLocation = activeLocation,
                onSearch = { role, loc ->
                    viewModel.findJobs(role, loc)
                    showSearchSheet = false
                }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// --- Helper Enums & Composables ---

private enum class FeedState {
    Loading, Empty, Content
}

@Composable
fun JobListView(
    jobs: List<JobPost>,
    onApply: (JobPost) -> Unit,
    onAutomate: (JobPost) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp) // More breathing room between cards
    ) {
        item {
            Text(
                text = "Results based on your preferences",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
            )
        }
        items(
            items = jobs
        ) { job ->
            JobCard(
                job = job,
                onApplyClick = { onApply(job) },
                onAutomateClick = { onAutomate(job) }
            )
        }
        item { Spacer(modifier = Modifier.height(80.dp)) } // Bottom padding for navigation bar
    }
}

@Composable
fun LoadingView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            strokeWidth = 4.dp,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Scanning available positions...",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "This might take a moment",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun EmptyStateView(onModifySearch: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Empty State Icon Circle
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.size(80.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Outlined.SearchOff,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "No jobs found",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "We couldn't find any matches for your current search criteria. Try broadening your location or role.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onModifySearch,
            shape = CircleShape
        ) {
            Text("Modify Search Settings")
        }
    }
}