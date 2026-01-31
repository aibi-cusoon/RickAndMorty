package com.geeks.rickmorty.domain.repository

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.domain.model.Character
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharactersPaging(): Flow<PagingData<Character>>

    suspend fun getCharacterById(id: Int): Either<Failure, Character>
}
