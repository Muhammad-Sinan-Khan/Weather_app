package com.botsheloramela.basicweatherapp.ui.viewmodel

import android.location.Location
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.botsheloramela.basicweatherapp.data.model.CurrentWeather
import com.botsheloramela.basicweatherapp.data.model.WeatherForecast
import com.botsheloramela.basicweatherapp.data.model.WeatherItem
import com.botsheloramela.basicweatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.botsheloramela.basicweatherapp.domain.usecase.GetDeviceLocationUseCase
import com.botsheloramela.basicweatherapp.domain.usecase.GetWeatherForecastUseCase
import com.botsheloramela.basicweatherapp.utils.DateTimeUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.Instant
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getWeatherForecastUseCase: GetWeatherForecastUseCase,
    private val getDeviceLocationUseCase: GetDeviceLocationUseCase,
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
    private val getSevereAlertsUseCase: com.botsheloramela.basicweatherapp.domain.usecase.GetSevereAlertsUseCase,
    private val getTravelAdvisoriesUseCase: com.botsheloramela.basicweatherapp.domain.usecase.GetTravelAdvisoriesUseCase
): ViewModel() {
    val locationState = mutableStateOf<Location?>(null)
    private val weatherForecastState = mutableStateOf<WeatherForecast?>(null)
    val currentWeatherState = mutableStateOf<CurrentWeather?>(null)
    val severeAlertsState = mutableStateOf<List<com.botsheloramela.basicweatherapp.data.model.Alert>>(emptyList())
    val travelAdvisoriesState = mutableStateOf<List<com.botsheloramela.basicweatherapp.data.model.Alert>>(emptyList())
    val errorState = mutableStateOf<String?>(null)

    /**
     * Fetch the device location.
     */
    fun getDeviceLocation() {
        viewModelScope.launch {
            val location = getDeviceLocationUseCase()
            locationState.value = location
        }
    }

    /**
     * Fetch the weather forecast based on the current location.
     */
    fun getWeatherForecast() {
        viewModelScope.launch {
            val location = locationState.value
            if (location != null) {
                try {
                    val weatherForecast = getWeatherForecastUseCase(
                        latitude = location.latitude,
                        longitude = location.longitude
                    )
                    weatherForecastState.value = weatherForecast
                } catch (e: Exception) {
                    errorState.value = e.message
                }
            }
        }
    }

    /**
     * Fetch the current weather based on the current location.
     */
    fun getCurrentWeather() {
        viewModelScope.launch {
            val location = locationState.value
            if (location != null) {
                try {
                    val currentWeather = getCurrentWeatherUseCase(
                        latitude = location.latitude,
                        longitude = location.longitude
                    )
                    currentWeatherState.value = currentWeather
                    // derive alerts and advisories
                    val alerts = getSevereAlertsUseCase(currentWeather)
                    severeAlertsState.value = alerts

                    val advisories = getTravelAdvisoriesUseCase(currentWeather)
                    travelAdvisoriesState.value = advisories
                } catch (e: Exception) {
                    errorState.value = e.message
                }
            }
        }
    }


    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentAndNextForecasts(): List<WeatherItem>? {
        return try {
            val currentTime = Instant.now().epochSecond

            // Filter the list to get the forecast closest to the current time and the next 4 forecasts
            val sortedForecasts = weatherForecastState.value?.list?.sortedBy { 
                DateTimeUtils.parseDtTxtToTimestamp(it.dt_txt) 
            }

            val index = sortedForecasts?.indexOfFirst { 
                DateTimeUtils.parseDtTxtToTimestamp(it.dt_txt) > currentTime 
            } ?: -1

            if (index != -1) {
                val endIndex = Math.min(index + 5, sortedForecasts?.size ?: 0)
                sortedForecasts?.subList(index, endIndex)
            } else {
                emptyList() // No future forecasts found
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}