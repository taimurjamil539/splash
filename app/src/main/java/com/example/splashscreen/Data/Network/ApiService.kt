package com.example.splashscreen.Data.Network

import com.example.NYtimeprojectBooks.BuildConfig
import retrofit2.http.Query
import com.example.splashscreen.Data.Model.Book
import com.example.splashscreen.Data.Model.Lists
import com.example.splashscreen.Data.Model.nytimes
import kotlinx.coroutines.NonCancellable.key
import retrofit2.http.GET



interface ApiService {
//https://api.nytimes.com/svc/books/v3/lists/overview.json?api-key=PsQi85jHGy41rIroS3XbQRA48ksAtiz7


    @GET("lists/overview.json")

suspend fun getbooklist(): nytimes
}
