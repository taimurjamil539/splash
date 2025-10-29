package com.example.splashscreen.Data.Model

data class Results(
    val bestsellers_date: String,
    val lists: List<Lists>,
    val monthly_uri: String,
    val next_published_date: String,
    val previous_published_date: String,
    val published_date: String,
    val published_date_description: String,
    val weekly_uri: String
)