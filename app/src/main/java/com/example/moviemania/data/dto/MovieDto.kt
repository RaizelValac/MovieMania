package com.example.moviemania.data.dto

import com.example.moviemania.data.local.MovieEntity
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)

data class MovieDtoResponse(
    @Json(name = "results")
    val result: List<MovieDto>
)
@JsonClass(generateAdapter = true)
data class MovieDto(
    @Json(name = "id") val id: Int,
    @Json(name = "original_title") val title: String,
    @Json(name = "overview") val overview: String,
    @Json(name = "poster_path") val posterPath: String?,
    @Json(name = "backdrop_path") val backdropPath: String?,
    @Json(name = "release_date") val releaseDate: String?,
    @Json(name = "vote_average") val voteAverage: Double
)
fun MovieDto.toEntity(): MovieEntity {
    val baseUrl = "https://image.tmdb.org/t/p/w500"

    return MovieEntity(
        id = id,
        title = title,
        overview = overview,
        posterUrl = if (posterPath != null) "$baseUrl$posterPath" else "",
        backdropUrl = if (backdropPath != null) "$baseUrl$backdropPath" else "",
        releaseDate = releaseDate ?: "Unknown",
        rating = voteAverage
    )
}