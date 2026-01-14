package com.geeks.rickmorty.data.datasource

import com.geeks.rickmorty.data.model.CharacterDto
import retrofit2.http.GET

interface RickAndMortyApi {

    @GET ("characters")
    suspend fun getAllCharacters(): List<CharacterDto>
}