package com.example.umoya.repositories

import android.util.Base64
import com.example.umoya.network.DarajaApiToken
import com.example.umoya.network.RetrofitClient

object DarajaRepository {
    private const val CONSUMER_KEY="UDVGfZDiyOg6s9fU67LBhuWWgSGNOhQtA9GNEUR7FGhPXOEG"
    private const val CONSUMER_SECRET="LVevJA2R7PnfeaN12WPYCDkBm1RnE0mcBQBEuh9fRpY21OO7CCjNKG2i5SmsIHXK"
    private val api= RetrofitClient.retrofit.create(DarajaApiToken::class.java)
    suspend fun generateToken(): String{
        val auth = "Basic " + Base64.encodeToString(
            "$CONSUMER_KEY:$CONSUMER_SECRET".toByteArray(),
            Base64.NO_WRAP
        )
        val response=api.getAccessToken(auth)
        return response.accessToken
    }

}
