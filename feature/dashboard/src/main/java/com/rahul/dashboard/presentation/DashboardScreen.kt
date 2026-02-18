package com.rahul.dashboard.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rahul.dashboard.DashboardViewModel
import com.rahul.dashboard.components.JobCard
import com.rahul.model.JobPost
import androidx.compose.foundation.lazy.items
import com.rahul.dashboard.components.SearchHeader

@Composable
fun DashboardScreen(
    onNavigateToProfile: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                windowInsets = WindowInsets(0),
                modifier = Modifier.height(84.dp)
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = { Text("Home") },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = { Text("Jobs") },
                    icon = { Icon(Icons.Default.Work, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    label = { Text("History") },
                    icon = { Icon(Icons.Default.History, contentDescription = null) }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> DashboardContent(onNavigateToProfile, viewModel, onSearchStarted = { selectedTab = 1 })
                1 -> {
                    val jobs by viewModel.jobs.collectAsState()
                    val isScanning by viewModel.isScanning.collectAsState()
                    // Use the correct version of JobFeedScreen defined below
                    JobFeedScreen(jobs = jobs, isScanning = isScanning, viewModel = viewModel)
                }
                2 -> {
                    HistoryScreen(viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardContent(
    onNavigateToProfile: () -> Unit,
    viewModel: DashboardViewModel,
    onSearchStarted: () -> Unit
) {
    val profile by viewModel.profileState.collectAsState(initial = null)
    val displayName = profile?.fullName?.split(" ")?.getOrNull(0) ?: "User"
    var showSearchSheet by remember { mutableStateOf(false) }
    val appliedCount by viewModel.appliedCount.collectAsState()

// In your StatCard

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "Hello $displayName!", style = MaterialTheme.typography.headlineMedium)
                Text(text = "Ready to automate today?", style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = onNavigateToProfile) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("Scanned", "0", Modifier.weight(1f))
            StatCard("Applied", appliedCount.toString(), Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Target Goal", style = MaterialTheme.typography.titleSmall)
                Text(profile?.targetSalary ?: "Not Set", style = MaterialTheme.typography.headlineSmall)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { viewModel.findJobs()
                      showSearchSheet = true},
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Find New Jobs")
        }
        if (showSearchSheet) {
            ModalBottomSheet(onDismissRequest = { showSearchSheet = false }) {
                SearchHeader(onSearch = { role, loc ->
                    viewModel.findJobs(role, loc)
                    showSearchSheet = false
                    onSearchStarted() // Moves the UI to the Jobs tab
                })
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineSmall)
        Text(text = description, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}