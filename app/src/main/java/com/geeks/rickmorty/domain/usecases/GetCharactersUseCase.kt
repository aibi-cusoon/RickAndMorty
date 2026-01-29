package com.geeks.rickmorty.domain.usecases

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository

class GetCharactersUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(): Either<Failure, List<Character>> = repository.getCharacters()
}
