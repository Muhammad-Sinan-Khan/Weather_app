package com.botsheloramela.basicweatherapp.domain.usecase

import com.botsheloramela.basicweatherapp.data.model.Alert
import com.botsheloramela.basicweatherapp.data.model.CurrentWeather
import javax.inject.Inject

class GetTravelAdvisoriesUseCase @Inject constructor() {
    operator fun invoke(currentWeather: CurrentWeather): List<Alert> {
        val advisories = mutableListOf<Alert>()
        val main = currentWeather.weather.getOrNull(0)?.main ?: ""
        val desc = currentWeather.weather.getOrNull(0)?.description ?: ""

        when {
            main.contains("Thunderstorm", true) -> advisories.add(Alert(type = "Travel", message = "Avoid non-essential travel. Heavy rain and lightning expected.", severity = "high"))
            main.contains("Rain", true) -> advisories.add(Alert(type = "Travel", message = "Carry an umbrella and drive carefully; roads may be slippery.", severity = "moderate"))
            main.contains("Snow", true) -> advisories.add(Alert(type = "Travel", message = "Icy roads likely — use caution and winter tyres.", severity = "high"))
            main.contains("Tornado", true) -> advisories.add(Alert(type = "Travel", message = "Seek shelter immediately; avoid travel.", severity = "critical"))
            desc.contains("fog", true) -> advisories.add(Alert(type = "Travel", message = "Low visibility due to fog — slow down and use lights.", severity = "moderate"))
            else -> advisories.add(Alert(type = "Travel", message = "No special travel advisories. Monitor conditions.", severity = "low"))
        }

        return advisories
    }
}
