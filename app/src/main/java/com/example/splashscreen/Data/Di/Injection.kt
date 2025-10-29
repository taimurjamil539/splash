package com.example.nytimesbooksapp.data.di


import com.example.NYtimeprojectBooks.BuildConfig
import com.example.splashscreen.Data.Network.ApiService
import com.example.splashscreen.Data.Network.interception
import com.example.splashscreen.Data.Reposistry.bookrepositryimp
import com.example.splashscreen.Domain.repositry.bookrepositry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object Modules {
    @Provides
    fun  provideretrofit(okHttpClient: OkHttpClient): Retrofit{
        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
    }
    @Provides
    fun provideApiservice(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
    @Provides
    fun provideinterception(): OkHttpClient{
        val logging = HttpLoggingInterceptor()
        logging.level = HttpLoggingInterceptor.Level.BODY //
        return OkHttpClient.Builder().addInterceptor(logging).addInterceptor(interception(BuildConfig.API_KEY)).build()
    }

    //    @Provides
//    fun providerepositry(apiService: APiService): bookrepositry{
//        return bookrepositryimp(apiService)
//    }
    @Provides
    fun provideBookRepo(aPiService: ApiService): bookrepositry {
           return bookrepositryimp(aPiService)
    }
}