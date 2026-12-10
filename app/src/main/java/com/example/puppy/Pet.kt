package com.example.puppy

data class Pet(
    val name: String,
    val description: String,
    val emoji: String,
    var rating: Int = 0,
    var liked: Boolean = false
)
