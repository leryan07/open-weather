package com.example.openweather.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.openweather.presentation.ui.results.ResultsScreen
import com.example.openweather.presentation.ui.search.WeatherSearch

@SuppressLint("MissingPermission")
@Composable
fun HomeScreen(
    snackbarHostState: SnackbarHostState,
    viewModel: WeatherViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val uiState = viewModel.state

    uiState.error?.let { errorMessage ->
        LaunchedEffect(errorMessage) {
            snackbarHostState.showSnackbar(errorMessage.asString(context))
            viewModel.onHomeUIEvent(HomeUIEvent.OnErrorMessageShown)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.width(64.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }

            uiState.weatherInfo != null -> {
                ResultsScreen(
                    uiState.weatherInfo!!,
                    { viewModel.onHomeUIEvent(HomeUIEvent.OnNewSearchClick) }
                )
            }

            else -> WeatherSearch(uiState, viewModel::onHomeUIEvent)
        }
    }
}