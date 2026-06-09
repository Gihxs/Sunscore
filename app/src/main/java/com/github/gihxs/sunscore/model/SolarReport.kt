package com.github.gihxs.sunscore.model

data class SolarReport(
    val address: String,
    val monthlyAvgKwh: Double,
    val annualKwh: Double,
    val paybackYears: Double,
    val tirPercent: Double,
    val monthlySavings: Double,
    val annualSavings: Double,
    val soilingLossPercent: Int,
    val riskScore: Int,
    val alerts: List<SolarAlert>
)

data class SolarAlert(
    val emoji: String,
    val message: String,
    val type: AlertType
)

enum class AlertType { WARNING, INFO, DANGER }