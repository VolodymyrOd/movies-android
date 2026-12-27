package com.twins.movies

import com.twins.movies.data.remote.api.MovieService
import com.twins.movies.model.MovieDetails
import com.twins.movies.model.PopularMoviesResponse
import retrofit2.Response

class FakeMovieService(
    private val popular: () -> Response<PopularMoviesResponse> = { error("not expected") },
    private val details: () -> Response<MovieDetails> = { error("not expected") },
) : MovieService {
    var requestedPage: Int? = null

    override suspend fun getPopularMovies(apiKey: String, page: Int): Response<PopularMoviesResponse> {
        requestedPage = page
        return popular()
    }

    override suspend fun getMovieDetails(id: Int, apiKey: String): Response<MovieDetails> = details()
}

fun movieDetails(id: Int) = MovieDetails(
    id = id, vote_count = 1, adult = false, backdrop_path = null, original_language = "en",
    original_title = "Title", overview = "Overview", poster_path = null, release_date = "2020-01-01",
    title = "Title", imdb_id = null, homepage = null, vote_average = 7.0, popularity = 1.0, video = false
)
