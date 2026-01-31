package com.geeks.rickmorty.di

import RickAndMortyApi
import com.geeks.rickmorty.data.datasource.createHttpLoggingInterceptor
import com.geeks.rickmorty.data.datasource.createOkHttpClient
import com.geeks.rickmorty.data.datasource.createRetrofit
import com.geeks.rickmorty.data.repository.CharacterRepositoryImpl
import com.geeks.rickmorty.data.repository.EpisodeRepositoryImpl
import com.geeks.rickmorty.domain.repository.CharacterRepository
import com.geeks.rickmorty.domain.repository.EpisodeRepository
import com.geeks.rickmorty.domain.usecases.GetCharacterByIdUseCase
import com.geeks.rickmorty.domain.usecases.GetCharactersPagingUseCase
import com.geeks.rickmorty.domain.usecases.GetEpisodesByIdsUseCase
import com.geeks.rickmorty.presentation.characters.CharactersViewModel
import com.geeks.rickmorty.presentation.detail.CharacterDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val appModule = module {

    single { createHttpLoggingInterceptor() }
    single { createOkHttpClient(get()) }
    single { createRetrofit(get()) }
    single<RickAndMortyApi> { get<Retrofit>().create(RickAndMortyApi::class.java) }

    single<CharacterRepository> { CharacterRepositoryImpl(api = get<RickAndMortyApi>()) }
    single<EpisodeRepository> { EpisodeRepositoryImpl(api = get<RickAndMortyApi>()) }


    factory { GetCharacterByIdUseCase(get()) }
    factory { GetEpisodesByIdsUseCase(get()) }

    factory { GetCharactersPagingUseCase(get()) }
    viewModel { CharactersViewModel(get()) }

    viewModel { CharactersViewModel(get()) }
    viewModel { CharacterDetailViewModel(get(), get()) }
}
