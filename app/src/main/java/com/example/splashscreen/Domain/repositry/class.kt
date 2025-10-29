package com.example.splashscreen.Domain.repositry

import com.example.splashscreen.Domain.model.Bookmodel


interface bookrepositry {
    suspend fun getbookmodel(): List<Bookmodel>
}