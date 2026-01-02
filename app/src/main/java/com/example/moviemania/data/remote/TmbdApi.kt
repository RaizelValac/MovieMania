package com.example.moviemania.data.remote

import com.example.moviemania.data.dto.MovieDtoResponse
import retrofit2.http.GET

interface TmdbApi {

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(): MovieDtoResponse
}