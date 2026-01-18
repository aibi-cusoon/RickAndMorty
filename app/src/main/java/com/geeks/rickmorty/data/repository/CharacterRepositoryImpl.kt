package com.geeks.rickmorty.data.repository

import android.util.Log
import com.geeks.rickmorty.data.datasource.RickAndMortyApi
import com.geeks.rickmorty.data.mappers.toDomain
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacters(): List<Character> {
        Log.d("RM_NET", "request getAllCharacters()")
        return api.getAllCharacters()
            .results
            .orEmpty()
            .filterNotNull()
            .map { it.toDomain() }
    }

    override suspend fun getCharacterById(id: Int): Character {
        return api.getCharacterById(id).toDomain()
    }
}
