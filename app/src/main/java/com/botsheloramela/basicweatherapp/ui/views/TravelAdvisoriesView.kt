package com.botsheloramela.basicweatherapp.ui.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.botsheloramela.basicweatherapp.ui.viewmodel.HomeViewModel
import com.botsheloramela.basicweatherapp.utils.Constants.SCREEN_PADDING

@Composable
fun TravelAdvisoriesView(
    viewModel: HomeViewModel
) {
    val advisories = viewModel.travelAdvisoriesState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SCREEN_PADDING)
    ) {
        Text(text = "Travel Advisories", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimary)
        Spacer(modifier = Modifier.padding(8.dp))

        if (advisories.isNotEmpty()) {
            for (a in advisories) {
                Text(text = "• ${a.message}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onPrimary)
                Spacer(modifier = Modifier.padding(6.dp))
            }
        } else {
            Text(text = "No current travel advisories.", color = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
