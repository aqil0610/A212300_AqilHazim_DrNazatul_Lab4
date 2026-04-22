package com.example.a212300_drnazatul_lab4.data

data class WorkUiState(
    val searchText: String = "",
    val displayedSearch: String = "",
    val allJobs: List<JobEntry> = emptyList(),
    val filteredJobs: List<JobEntry> = emptyList(),
    val selectedJob: JobEntry? = null,
    val selectedMenu: String = "Home"
)