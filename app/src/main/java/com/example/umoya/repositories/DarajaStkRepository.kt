package com.example.umoya.repositories

import android.util.Base64
import com.example.umoya.network.DarajaStkApi
import com.example.umoya.network.RetrofitClient
import com.example.umoya.network.STKPushRequest
import com.example.umoya.network.StkPushResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DarajaStkRepository {
    private const val BUSINESS_SHORT_CODE="174379"
    private const val PASSKEY="bfb279f9aa9bdbcf158e97dd71a467cd2e0c893059b10f78e6b72ada1ed2c919"
    private val api= RetrofitClient.retrofit.create(DarajaStkApi::class.java)
    suspend fun pushStk(
        token: String,
        phone: String,
        amount: String
    ): StkPushResponse{
        val timestamp=getTimeStamp()
        val password=generatePassword(timestamp)
        val request= STKPushRequest(
            businessShortCode = BUSINESS_SHORT_CODE,
            password = password,
            timestamp = timestamp,
            amount = amount,
            partyA = phone,
            partyB = BUSINESS_SHORT_CODE,
            phoneNumber = phone,
            callBackURL = "https://example.com/callback",
            accountReference = "TEST",
            transactionDesc = "Test Payment"
        )
        return withContext(Dispatchers.IO) {
            api.stkPush("Bearer $token", request)
        }
    }
    private fun getTimeStamp(): String= SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(
        Date()
    )
    private fun generatePassword(timestamp: String): String {
        val data=BUSINESS_SHORT_CODE+PASSKEY+timestamp
        return Base64.encodeToString(data.toByteArray(),
            Base64.NO_WRAP)
    }
}