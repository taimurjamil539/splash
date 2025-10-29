package com.example.splashscreen.Domain

import com.example.splashscreen.Data.Common.Resources
import com.example.splashscreen.Data.Model.Lists
import com.example.splashscreen.Domain.model.Bookmodel
import com.example.splashscreen.Domain.repositry.bookrepositry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class bookusecase(private val bookrepositry: bookrepositry){
    operator fun invoke(): Flow<Resources<List<Bookmodel>>> = flow {
        emit(Resources.Loading())
        try {
            emit(Resources.Success(bookrepositry.getbookmodel()))
        }
        catch (e: Exception){
            emit(Resources.Error(e.message.toString()))
        }

    }
}