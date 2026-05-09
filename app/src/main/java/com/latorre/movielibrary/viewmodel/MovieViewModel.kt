package com.latorre.movielibrary.viewmodel

import androidx.lifecycle.*
import com.latorre.movielibrary.model.Movie
import com.latorre.movielibrary.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    val movies: LiveData<List<Movie>> = repository.getMovies()

    private val _selectedMovieId = MutableLiveData<Int>()
    val selectedMovie: LiveData<Movie> = _selectedMovieId.switchMap { id ->
        repository.getMovie(id)
    }

    fun loadMovie(id: Int) {
        _selectedMovieId.value = id
    }

    fun insert(movie: Movie) = viewModelScope.launch {
        repository.insert(movie)
    }

    fun update(movie: Movie) = viewModelScope.launch {
        repository.update(movie)
    }

    fun delete(movie: Movie) = viewModelScope.launch {
        repository.delete(movie)
    }
}

class MovieViewModelFactory(private val repository: MovieRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MovieViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}