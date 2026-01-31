package com.geeks.rickmorty.domain.usecases

import androidx.paging.PagingData
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class GetCharactersPagingUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke(): Flow<PagingData<Character>> = repository.getCharactersPaging()
}
