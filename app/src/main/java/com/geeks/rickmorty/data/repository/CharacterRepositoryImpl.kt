package com.geeks.rickmorty.data.repository

import RickAndMortyApi
import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.data.common.makeRequest
import com.geeks.rickmorty.data.mappers.toDomain
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacters(): Either<Failure, List<Character>> =
        makeRequest {
            api.getAllCharacters()
                .results
                .orEmpty()
                .filterNotNull()
                .map { it.toDomain() }
        }

    override suspend fun getCharacterById(id: Int): Either<Failure, Character> =
        makeRequest { api.getCharacterById(id).toDomain() }

}
