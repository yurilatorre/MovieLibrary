package com.latorre.movielibrary.db

import com.latorre.movielibrary.model.Movie

fun MovieEntity.toMovie(): Movie = Movie(
    id = id,
    title = title,
    year = year,
    genre = genre,
    rating = rating,
    watched = watched,
    inProgress = inProgress,
    category = category
)

fun Movie.toEntity(): MovieEntity = MovieEntity(
    id = id,
    title = title,
    year = year,
    genre = genre,
    rating = rating,
    watched = watched,
    inProgress = inProgress,
    category = category
)