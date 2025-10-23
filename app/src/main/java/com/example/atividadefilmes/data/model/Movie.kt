package com.example.atividadefilmes.data.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String,
    val year: String,
    val rating: Double
)
