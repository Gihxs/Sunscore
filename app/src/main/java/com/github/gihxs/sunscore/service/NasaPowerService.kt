package com.github.gihxs.sunscore.service

import com.github.gihxs.sunscore.model.SolarApiResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NasaPowerService {

    @GET("api/temporal/climatology/point")
    suspend fun getSolarData(
        @Query("parameters") parameters: String = "ALLSKY_SFC_SW_DWN",
        @Query("community") community: String = "RE",
        @Query("longitude") longitude: Double,
        @Query("latitude") latitude: Double,
        @Query("format") format: String = "JSON",
        @Query("header") header: Boolean = false
    ): Response<SolarApiResponse>
}