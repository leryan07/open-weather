package com.example.openweather.presentation.ui.search

import android.Manifest
import android.annotation.SuppressLint
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.openweather.R
import com.example.openweather.presentation.HomeUIEvent
import com.example.openweather.presentation.HomeUIState

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherSearch(
    uiState: HomeUIState,
    onUIEvent: (HomeUIEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        onUIEvent(HomeUIEvent.OnLocationSearchClick)
    }

    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "OpenWeather", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.city,
            onValueChange = { onUIEvent(HomeUIEvent.OnCityChange(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.city) + " *") },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = uiState.stateCode,
            onValueChange = { onUIEvent(HomeUIEvent.OnStateCodeChange(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.state_code)) },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = uiState.countryCode,
            onValueChange = { onUIEvent(HomeUIEvent.OnCountryCodeChange(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.country_code)) },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Button(onClick = {
                onUIEvent(HomeUIEvent.OnSearchClick)
            }) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = stringResource(R.string.search_button)
                )
            }
            Button(onClick = {
                permissionLauncher.launch(arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ))
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_my_location_24),
                    contentDescription = stringResource(
                        R.string.current_location_button
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        uiState.formError?.let {
            Text(text = it.asString(context), color = Color.Red)
        }
    }
}