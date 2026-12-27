package com.twins.movies.data.repository

import com.twins.movies.data.remote.api.MovieService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ApplicationComponent
import javax.inject.Singleton

@Module
@InstallIn(ApplicationComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMovieRepository(
        service: MovieService,
    ): MovieRepository {
        return MovieRepository(service)
    }
}