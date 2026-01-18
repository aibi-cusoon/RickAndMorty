package com.geeks.rickmorty.domain.usecases

import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository

class GetCharacterByIdUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int): Character = repository.getCharacterById(id)
}
