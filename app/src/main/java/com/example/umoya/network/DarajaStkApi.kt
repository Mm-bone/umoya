package com.example.umoya.network

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface DarajaStkApi {
    @POST("mpesa/stkpush/v1/processrequest")
    suspend fun stkPush(
        @Header("Authorization") auth: String,
        @Body request: STKPushRequest
    ): StkPushResponse
}