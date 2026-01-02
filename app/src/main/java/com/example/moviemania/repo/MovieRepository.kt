package com.example.moviemania.repo

import com.example.moviemania.data.dto.toEntity
import com.example.moviemania.data.local.MovieDao
import com.example.moviemania.data.local.MovieDatabase
import com.example.moviemania.data.local.MovieEntity
import com.example.moviemania.data.remote.TmdbApi
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val api: TmdbApi,
    private val dao: MovieDao
) {

    val movies: Flow<List<MovieEntity>> = dao.getMovies()

    suspend fun refreshMovies() {
        try {
            val response = api.getNowPlayingMovies()
            val movies = response.result.map { it.toEntity() }

            dao.clearMovies()
            dao.insertMovies(movies)
        }
        catch (e: Exception) {
            e.printStackTrace()
        }
    }







}

