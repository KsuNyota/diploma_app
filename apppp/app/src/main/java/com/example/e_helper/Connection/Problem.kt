package com.example.e_helper.Connection

data class Problem(
    val DepartmentUserName: String,
    val PatronymicUser: String,
    val SurnameUser: String,
    val problemDescription: String,
    val userName: String,
    val Stairs: String,
    val Class: String,
    var ImageUrl: String?,
    val idUser: String,
    val formattedTime: String
)
