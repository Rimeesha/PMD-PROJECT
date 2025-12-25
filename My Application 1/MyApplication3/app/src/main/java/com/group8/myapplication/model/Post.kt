package com.group8.myapplication.model

data class Post(
    val id: String,
    val userId: String, // new field to track owner
    val origin: String,
    val destination: String,
    val date: String,
    val time: String,
    val contact: String,
    val notes: String,
    val timestamp: Long
)
