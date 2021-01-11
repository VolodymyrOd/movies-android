package com.twins.testapp.data.repository

import com.twins.testapp.data.remote.api.TestService
import com.twins.testapp.helpers.safeApiCall
import com.twins.testapp.model.Movie
import com.twins.testapp.model.MovieDetails
import com.twins.testapp.model.PopularMoviesResponse
import com.twins.testapp.model.ResultWrapper
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import timber.log.Timber
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val testService: TestService,
) {
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO

    suspend fun getMovies(page: Int): ResultWrapper<PopularMoviesResponse?> {
        val apiKey = "YOUR_TMDB_API_KEY"
        return safeApiCall(dispatcher) {
            testService.getPopularMovies(apiKey, page).body()
        }
    }

    suspend fun getMovieDetails(id: Int): ResultWrapper<MovieDetails?> {
        val apiKey = "YOUR_TMDB_API_KEY"
        return safeApiCall(dispatcher) {
            testService.getMovieDetails(id, apiKey).body()
        }
    }
}