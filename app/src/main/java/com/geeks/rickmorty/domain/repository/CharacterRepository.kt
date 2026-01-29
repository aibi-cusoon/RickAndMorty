package com.geeks.rickmorty.domain.repository

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.domain.model.Character

interface CharacterRepository {
    suspend fun getCharacters(): Either<Failure, List<Character>>
    suspend fun getCharacterById(id: Int): Either<Failure, Character>
}
