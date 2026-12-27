package com.twins.movies.ui.movieDetails

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.twins.movies.AppConstants.Companion.DATA_ERROR
import com.twins.movies.AppConstants.Companion.INTERNET_ERROR
import com.twins.movies.AppConstants.Companion.UNKNOWN_ERROR
import com.twins.movies.data.repository.MovieRepository
import com.twins.movies.model.AppResponse
import com.twins.movies.model.MovieDetails
import com.twins.movies.model.ResultWrapper
import kotlinx.coroutines.launch
import timber.log.Timber

class MovieDetailsViewModel @ViewModelInject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {
    val movieDetailsLiveData = MutableLiveData<AppResponse<MovieDetails>>()

    fun getDetails(id: Int) {
        viewModelScope.launch {
            when (val response = movieRepository.getMovieDetails(id)) {
                is ResultWrapper.Success -> {
                    val data = response.value
                    if (data !== null) {
                        movieDetailsLiveData.value = AppResponse.Success(data)
                    }else{
                        movieDetailsLiveData.value = AppResponse.Error(DATA_ERROR)
                    }
                }
                is ResultWrapper.NetworkError -> {
                    movieDetailsLiveData.value = AppResponse.Error(INTERNET_ERROR)
                    Timber.i("NetworkError")
                }
                is ResultWrapper.GenericError -> {
                    movieDetailsLiveData.value = AppResponse.Error(UNKNOWN_ERROR)
                    Timber.i("GenericError")
                }
            }
        }
    }
}