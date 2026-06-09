package com.github.gihxs.sunscore.service

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NasaPowerServiceFactory {

    fun create(): NasaPowerService {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://power.larc.nasa.gov/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(NasaPowerService::class.java)
    }
}