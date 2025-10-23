package com.example.atividadefilmes.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atividadefilmes.data.model.Movie
import com.example.atividadefilmes.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class MovieViewModel(
    private val repo: MovieRepository = MovieRepository()
) : ViewModel() {

    val movies: StateFlow<List<Movie>> = repo.movies

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    val filtered: StateFlow<List<Movie>> =
        combine(repo.movies, _query) { list, q ->
            val t = q.trim()
            if (t.isEmpty()) list
            else list.filter {
                it.title.contains(t, ignoreCase = true) || it.year.contains(t)
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = repo.movies.value
        )

    fun onSearch(text: String) { _query.value = text }

    fun get(id: Int): Movie? = repo.getById(id)
    fun add(newMovie: Movie) = repo.insert(newMovie)
    fun edit(updated: Movie) = repo.update(updated)
    fun remove(id: Int) = repo.delete(id)
}
