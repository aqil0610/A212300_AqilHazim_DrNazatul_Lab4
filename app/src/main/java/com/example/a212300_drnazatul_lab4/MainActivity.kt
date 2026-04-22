package com.example.a212300_drnazatul_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Imports from your other folders
import com.example.a212300_drnazatul_lab4.Screens.ApplicationScreen
import com.example.a212300_drnazatul_lab4.Screens.JobDetailsScreen
import com.example.a212300_drnazatul_lab4.Screens.JobSearchScreen
import com.example.a212300_drnazatul_lab4.ui.theme.A212300_DrNazatul_Lab4Theme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A212300_DrNazatul_Lab4Theme {
                val viewModel: WorkViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                val navController = rememberNavController()
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route ?: "Home"

                val screenTitle = when (currentRoute) {
                    "Details" -> "Job Details"
                    "Apply" -> "Application Form"
                    else -> "WorkStreet"
                }

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(screenTitle) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            navigationIcon = {
                                if (navController.previousBackStackEntry != null) {
                                    IconButton(onClick = { navController.navigateUp() }) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                                    }
                                }
                            }
                        )
                    },

                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "Home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("Home") {
                            JobSearchScreen(
                                uiState = uiState,
                                onSearchTextChanged = { viewModel.updateSearchText(it) },
                                onSearchClicked = { viewModel.performSearch() },
                                onJobSelected = { job ->
                                    viewModel.selectJob(job)
                                    navController.navigate("Details")
                                },
                                onMenuSelected = { viewModel.updateBottomMenu(it) }
                            )
                        }
                        composable("Details") {
                            JobDetailsScreen(
                                job = uiState.selectedJob,
                                onApplyClicked = {
                                    navController.navigate("Apply")
                                }
                            )
                        }
                        composable("Apply") {
                            ApplicationScreen(
                                job = uiState.selectedJob,
                                onSubmitClicked = {
                                    navController.popBackStack("Home", inclusive = false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}