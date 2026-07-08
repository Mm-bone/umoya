package com.example.umoya.network

import retrofit2.http.GET
import retrofit2.http.Header

interface DarajaApiToken {
    @GET("oauth/v1/generate?grant_type=client_credentials")
    suspend fun getAccessToken(
        @Header("Authorization") authorization: String
    ):TokenResponse
}