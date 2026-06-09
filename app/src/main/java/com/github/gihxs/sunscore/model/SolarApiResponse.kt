package com.github.gihxs.sunscore.model

data class SolarApiResponse(
    val properties: SolarProperties
)

data class SolarProperties(
    val parameter: SolarParameters
)

data class SolarParameters(
    val ALLSKY_SFC_SW_DWN: Map<String, Double>
)