# Movies — Android

A movie browser built on the [TMDB API](https://developer.themoviedb.org/): an endless list of
popular films and a details screen.

## Features

- Popular movies with page-by-page loading (Paging 3)
- Movie details screen
- Pull to refresh
- Separate handling of network and API errors
- Light and dark theme resources

## Tech stack

Kotlin, Coroutines and Flow, Hilt, Paging 3, Navigation Component, Retrofit, OkHttp, Moshi,
View Binding, Timber. Min SDK 21.

## Architecture

```mermaid
flowchart LR
    UI[Fragments] --> VM[ViewModels]
    VM --> PS[MoviesPagingSource]
    VM --> R[MovieRepository]
    PS --> R
    R --> S[MovieService - Retrofit]
    S --> API[(TMDB API)]
```

## Setup

1. Get an API key at [themoviedb.org](https://www.themoviedb.org/settings/api).
2. Copy `apikey.properties.example` to `apikey.properties` and put the key in it.
3. The project uses Android Gradle Plugin 4.1 and Gradle 6.5, so build it with JDK 11.

## Tests

Unit tests for the repository and the details ViewModel are in `app/src/test`:

```
./gradlew testDebugUnitTest
```

This product uses the TMDB API but is not endorsed or certified by TMDB.
