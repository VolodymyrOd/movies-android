package com.twins.movies.data.repository

import com.twins.movies.BuildConfig
import com.twins.movies.data.remote.api.MovieService
import com.twins.movies.helpers.safeApiCall
import com.twins.movies.model.MovieDetails
import com.twins.movies.model.PopularMoviesResponse
import com.twins.movies.model.ResultWrapper
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val movieService: MovieService,
) {
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
    private val apiKey: String by lazy { BuildConfig.API_KEY }

    suspend fun getMovies(page: Int): ResultWrapper<PopularMoviesResponse?> {
        return safeApiCall(dispatcher) {
            movieService.getPopularMovies(apiKey, page).body()
        }
    }

    suspend fun getMovieDetails(id: Int): ResultWrapper<MovieDetails?> {
        return safeApiCall(dispatcher) {
            movieService.getMovieDetails(id, apiKey).body()
        }
    }
}