package com.geeks.rickmorty.di

import com.geeks.rickmorty.data.datasource.RickAndMortyApi
import com.geeks.rickmorty.data.datasource.createHttpLoggingInterceptor
import com.geeks.rickmorty.data.datasource.createOkHttpClient
import com.geeks.rickmorty.data.datasource.createRetrofit
import com.geeks.rickmorty.data.repository.CharacterRepositoryImpl
import com.geeks.rickmorty.domain.repository.CharacterRepository
import com.geeks.rickmorty.domain.usecases.GetCharacterByIdUseCase
import com.geeks.rickmorty.domain.usecases.GetCharactersUseCase
import com.geeks.rickmorty.presentation.characters.CharactersViewModel
import com.geeks.rickmorty.presentation.detail.CharacterDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val appModule = module {

    // Network
    single { createHttpLoggingInterceptor() }
    single { createOkHttpClient(get()) }
    single { createRetrofit(get()) }
    single<RickAndMortyApi> { get<Retrofit>().create(RickAndMortyApi::class.java) }

    // Repository
    single<CharacterRepository> { CharacterRepositoryImpl(api = get()) }

    // UseCases
    factory { GetCharactersUseCase(get()) }
    factory { GetCharacterByIdUseCase(get()) }

    // ViewModels
    viewModel { CharactersViewModel(get()) }
    viewModel { CharacterDetailViewModel(get()) }
}

