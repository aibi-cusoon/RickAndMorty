package com.geeks.rickmorty.data.repository

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.data.common.toFailure
import com.geeks.rickmorty.data.datasource.RickAndMortyApi
import com.geeks.rickmorty.data.mappers.toDomain
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacters(): Either<Failure, List<Character>> {
        return try {
            val data = api.getAllCharacters()
                .results
                .orEmpty()
                .filterNotNull()
                .map { it.toDomain() }

            Either.Right(data)
        } catch (t: Throwable) {
            Either.Left(t.toFailure())
        }
    }

    override suspend fun getCharacterById(id: Int): Either<Failure, Character> {
        return try {
            Either.Right(api.getCharacterById(id).toDomain())
        } catch (t: Throwable) {
            Either.Left(t.toFailure())
        }
    }
}
