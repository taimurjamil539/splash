package com.example.splashscreen.Data.Common

import com.example.splashscreen.Data.Model.Book

import com.example.splashscreen.Domain.model.Bookmodel


fun Book.toDomain(): Bookmodel{
    return Bookmodel(
        title = title,
        author = author,
        description = description,
        publisher = publisher,
        rank = rank,
        Bookimage = book_image,

    )


}