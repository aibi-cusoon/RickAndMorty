package com.geeks.rickmorty.data.datasource

import com.geeks.rickmorty.data.model.CharacterDto
import com.geeks.rickmorty.data.model.CharactersResponseDto
import retrofit2.http.GET
import retrofit2.http.Path


interface RickAndMortyApi {

    @GET("character")
    suspend fun getAllCharacters(): CharactersResponseDto

    @GET("character/{id}")
    suspend fun getCharacterById(
        @Path("id") id: Int
    ): CharacterDto
}