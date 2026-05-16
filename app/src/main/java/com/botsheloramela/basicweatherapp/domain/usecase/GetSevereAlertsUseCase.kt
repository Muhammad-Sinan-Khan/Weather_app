package com.botsheloramela.basicweatherapp.domain.usecase

import com.botsheloramela.basicweatherapp.data.model.Alert
import com.botsheloramela.basicweatherapp.data.model.CurrentWeather
import javax.inject.Inject

class GetSevereAlertsUseCase @Inject constructor() {
    operator fun invoke(currentWeather: CurrentWeather): List<Alert> {
        val alerts = mutableListOf<Alert>()
        val main = currentWeather.weather.getOrNull(0)?.main ?: ""
        val desc = currentWeather.weather.getOrNull(0)?.description ?: ""

        if (main.contains("Tornado", true)) {
            alerts.add(Alert(type = "Tornado", message = "Tornado warning — seek shelter immediately", severity = "critical"))
        }

        if (main.contains("Thunderstorm", true) || desc.contains("severe", true)) {
            alerts.add(Alert(type = "Thunderstorm", message = "Severe thunderstorm — avoid open areas", severity = "high"))
        }

        if (main.contains("Extreme", true) || main.contains("Storm", true)) {
            alerts.add(Alert(type = "Storm", message = "Storm warning — expect hazardous conditions", severity = "high"))
        }

        return alerts
    }
}
