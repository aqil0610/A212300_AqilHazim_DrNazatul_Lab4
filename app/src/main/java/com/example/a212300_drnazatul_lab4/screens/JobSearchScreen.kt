package com.example.a212300_drnazatul_lab4.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212300_drnazatul_lab4.data.JobEntry
import com.example.a212300_drnazatul_lab4.data.WorkUiState

@Composable
fun JobSearchScreen(
    uiState: WorkUiState,
    onSearchTextChanged: (String) -> Unit,
    onSearchClicked: () -> Unit,
    onJobSelected: (JobEntry) -> Unit,
    onMenuSelected: (String) -> Unit
) {
    // Removed nested Scaffold to avoid layout issues with MainActivity's Scaffold
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = uiState.searchText,
                onValueChange = onSearchTextChanged,
                placeholder = { Text("Search jobs...") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                shape = RoundedCornerShape(8.dp)
            )

            Button(
                onClick = onSearchClicked,
                modifier = Modifier.height(56.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Filled.Search, contentDescription = "Search")
            }
        }

        if (uiState.displayedSearch.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Showing results for: \"${uiState.displayedSearch}\"",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Available Jobs", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f) // Use weight to allow the rest of the column to be stable
        ) {
            items(uiState.filteredJobs) { job ->
                JobCardCompact(job = job, onClick = { onJobSelected(job) })
            }
        }

        // Moved NavigationBar here if it's meant to be screen-specific, 
        // but it's better handled in MainActivity if it's global.
        // Keeping it here for now but simplifying.
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            NavigationBarItem(
                selected = uiState.selectedMenu == "Home",
                onClick = { onMenuSelected("Home") },
                label = { Text("Home") },
                icon = { Icon(Icons.Filled.Home, contentDescription = "Home") }
            )
            NavigationBarItem(
                selected = uiState.selectedMenu == "Feed",
                onClick = { onMenuSelected("Feed") },
                label = { Text("Feed") },
                icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Feed") }
            )
            NavigationBarItem(
                selected = uiState.selectedMenu == "Profile",
                onClick = { onMenuSelected("Profile") },
                label = { Text("Profile") },
                icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") }
            )
        }
    }
}

@Composable
fun JobCardCompact(job: JobEntry, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = job.company,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = job.salary,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}