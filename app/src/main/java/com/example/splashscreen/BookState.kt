package com.example.splashscreen

import com.example.splashscreen.Domain.model.Bookmodel

sealed class BookState{
    object Loading: BookState()
    data class Success(val books: List<Bookmodel> = emptyList()): BookState()
    data class Error(val messgae: String? = null):BookState()
}
