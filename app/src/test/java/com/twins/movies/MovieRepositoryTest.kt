package com.twins.movies

import com.twins.movies.data.repository.MovieRepository
import com.twins.movies.model.PopularMoviesResponse
import com.twins.movies.model.ResultWrapper
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.Response
import java.io.IOException

class MovieRepositoryTest {

    @Test
    fun `returns the requested page on success`() = runBlocking {
        val body = PopularMoviesResponse(page = 2, results = emptyList(), total_pages = 5, total_results = 100)
        val service = FakeMovieService(popular = { Response.success(body) })

        val result = MovieRepository(service).getMovies(2)

        assertEquals(2, service.requestedPage)
        assertEquals(ResultWrapper.Success(body), result)
    }

    @Test
    fun `maps IOException to NetworkError`() = runBlocking {
        val service = FakeMovieService(popular = { throw IOException("offline") })

        val result = MovieRepository(service).getMovies(1)

        assertEquals(ResultWrapper.NetworkError, result)
    }

    @Test
    fun `maps unexpected exception to GenericError`() = runBlocking {
        val service = FakeMovieService(details = { throw IllegalStateException("boom") })

        val result = MovieRepository(service).getMovieDetails(1)

        assertTrue(result is ResultWrapper.GenericError)
    }
}
