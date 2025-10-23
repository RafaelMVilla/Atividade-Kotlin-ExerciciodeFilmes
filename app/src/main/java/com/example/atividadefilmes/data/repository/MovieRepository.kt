package com.example.atividadefilmes.data.repository

import com.example.atividadefilmes.data.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MovieRepository {

    private val _movies = MutableStateFlow(
        listOf(
            Movie(1, "Inception",
                "Um ladrão invade sonhos para roubar segredos corporativos.",
                "https://image.tmdb.org/t/p/w342/qmDpIHrmpJINaRKAfWQfftjCdyi.jpg",
                "2010", 8.3),
            Movie(2, "Interstellar",
                "Exploradores viajam por um buraco de minhoca para salvar a humanidade.",
                "https://image.tmdb.org/t/p/w342/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg",
                "2014", 8.4),
            Movie(3, "The Dark Knight",
                "Batman enfrenta o Coringa em uma Gotham em caos.",
                "https://image.tmdb.org/t/p/w342/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
                "2008", 8.5)
        )
    )
    val movies = _movies.asStateFlow()

    private var nextId = (_movies.value.maxOfOrNull { it.id } ?: 0) + 1

    fun insert(movie: Movie) {
        val toAdd = movie.copy(id = nextId++)
        _movies.value = _movies.value + toAdd
    }

    fun update(movie: Movie) {
        _movies.value = _movies.value.map { if (it.id == movie.id) movie else it }
    }

    fun delete(id: Int) {
        _movies.value = _movies.value.filterNot { it.id == id }
    }

    fun getById(id: Int): Movie? = _movies.value.firstOrNull { it.id == id }
}
