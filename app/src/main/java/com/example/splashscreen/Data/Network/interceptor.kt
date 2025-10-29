package com.example.splashscreen.Data.Network

import okhttp3.Interceptor
import okhttp3.Response

class interception(private val apikey: String): Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val request=chain.request()
        val newurl=request.url.newBuilder().addQueryParameter("api-key",apikey)
        val newrequest=request.newBuilder().url("${newurl}").build()
        return chain.proceed(newrequest)
    }

}
