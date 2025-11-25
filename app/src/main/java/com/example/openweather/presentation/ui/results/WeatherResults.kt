package com.example.openweather.presentation.ui.results

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.openweather.R
import com.example.openweather.domain.weather.WeatherInfo

@Composable
fun ResultsScreen(
    weatherInfo: WeatherInfo,
    onNewSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        with(weatherInfo) {
            Text(text = cityName, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = stringResource(
                R.string.temperature_placeholder,
                temperature.toString()
            ))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = mainDescription)
            AsyncImage(
                model = iconImageUrl,
                contentDescription = "$description icon image",
                modifier = Modifier.size(128.dp),
                error = painterResource(id = R.drawable.baseline_broken_image_24),
                placeholder = painterResource(id = R.drawable.loading_img)
            )
            Text(text = stringResource(
                R.string.high_low_temperature_placeholder,
                temperatureMax.toString(),
                temperatureMin.toString()
            ))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = stringResource(
                R.string.feels_like_temperature_placeholder,
                feelsLike.toString()
            ))
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onNewSearch) {
                Text(text = stringResource(R.string.retry_search))
            }
        }
    }
}