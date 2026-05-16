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
fun SevereAlertsView(
    viewModel: HomeViewModel
) {
    val alerts = viewModel.severeAlertsState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SCREEN_PADDING)
    ) {
        Text(text = "Severe Weather Alerts", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimary)
        Spacer(modifier = Modifier.padding(8.dp))
        if (alerts.isEmpty()) {
            Text(text = "No severe alerts at this time.", color = MaterialTheme.colorScheme.onPrimary)
        } else {
            for (a in alerts) {
                Text(text = "• ${a.message}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.padding(6.dp))
            }
        }
    }
}
