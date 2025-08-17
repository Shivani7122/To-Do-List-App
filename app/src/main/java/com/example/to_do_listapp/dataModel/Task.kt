package com.example.to_do_listapp.dataModel

data class Task(
    val id: Int,
    var title: String,
    var isDone: Boolean = false
)
