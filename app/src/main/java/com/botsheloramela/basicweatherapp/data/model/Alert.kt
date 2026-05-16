package com.botsheloramela.basicweatherapp.data.model

data class Alert(
    val type: String,
    val message: String,
    val severity: String = "moderate"
)
