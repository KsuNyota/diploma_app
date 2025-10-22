package com.example.e_helper.Connection

data class Done(
    val idUser: String,
    val DepartmentUserName: String,
    val SurnameUser: String="",
    val userName: String,
    val PatronymicUser: String="",
    val problemsDescription: String,
    val Image: String?="",
    val SurnameIT: String="",
    val NameIT: String="",
    val PatronymicIT: String="",
    var counts: Int = 1
)
