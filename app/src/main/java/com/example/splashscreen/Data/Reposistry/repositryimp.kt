    package com.example.splashscreen.Data.Reposistry

    import com.example.splashscreen.Data.Network.ApiService
    import com.example.splashscreen.Domain.model.Bookmodel
    import com.example.splashscreen.Domain.repositry.bookrepositry
    import com.example.splashscreen.Data.Common.toDomain   // 👈 ye line zaroor add kar



    class bookrepositryimp(private val apiService: ApiService): bookrepositry {
        override suspend fun getbookmodel(): List<Bookmodel> {
           return apiService.getbooklist().results.lists.flatMap { it.books }.map {  it.toDomain()}
        }
    }