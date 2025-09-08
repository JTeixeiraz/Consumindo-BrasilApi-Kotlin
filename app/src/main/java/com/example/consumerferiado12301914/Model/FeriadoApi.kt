package com.example.consumerferiado12301914.Model

import retrofit2.Response
import retrofit2.http.GET

interface FeriadoApi {
    @GET("api/feriados/v1/2025")
    suspend fun getFeriados(): Response<List<Feriado>>;
}