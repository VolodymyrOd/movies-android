package com.twins.movies

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.twins.movies.data.repository.MovieRepository
import com.twins.movies.model.AppResponse
import com.twins.movies.model.MovieDetails
import com.twins.movies.ui.movieDetails.MovieDetailsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import retrofit2.Response
import java.io.IOException
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@ExperimentalCoroutinesApi
class MovieDetailsViewModelTest {

    @get:Rule
    val instantExecutor = InstantTaskExecutorRule()

    @Before
    fun setUp() = Dispatchers.setMain(Dispatchers.Unconfined)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `publishes movie details on success`() {
        val details = movieDetails(7)
        val viewModel = viewModel(FakeMovieService(details = { Response.success(details) }))

        assertEquals(AppResponse.Success(details), load(viewModel))
    }

    @Test
    fun `publishes a connection error when offline`() {
        val viewModel = viewModel(FakeMovieService(details = { throw IOException() }))

        assertEquals(AppResponse.Error<MovieDetails>(AppConstants.INTERNET_ERROR), load(viewModel))
    }

    private fun viewModel(service: FakeMovieService) = MovieDetailsViewModel(MovieRepository(service))

    // The repository switches to Dispatchers.IO, so wait for the value to arrive.
    private fun load(viewModel: MovieDetailsViewModel): AppResponse<MovieDetails>? {
        val latch = CountDownLatch(1)
        var value: AppResponse<MovieDetails>? = null
        val observer = Observer<AppResponse<MovieDetails>> {
            value = it
            latch.countDown()
        }
        viewModel.movieDetailsLiveData.observeForever(observer)
        viewModel.getDetails(7)
        latch.await(5, TimeUnit.SECONDS)
        viewModel.movieDetailsLiveData.removeObserver(observer)
        return value
    }
}
