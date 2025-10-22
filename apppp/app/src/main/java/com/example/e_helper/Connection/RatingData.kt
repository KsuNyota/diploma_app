package com.example.e_helper.Connection

data class RatingData(
    val idUser: String,
    val surname: String,
    val name: String,
    val patronymic: String,
    var stars: Float,
    var count: Int = 1
)
