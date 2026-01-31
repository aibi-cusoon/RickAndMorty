package com.geeks.rickmorty.data.repository

import RickAndMortyApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.data.common.makeRequest
import com.geeks.rickmorty.data.paging.CharactersPagingSource
import com.geeks.rickmorty.data.mappers.toDomain
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override fun getCharactersPaging(): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 2,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { CharactersPagingSource(api) }
        ).flow
    }
    override suspend fun getCharacterById(id: Int): Either<Failure, Character> =
        makeRequest {
            api.getCharacterById(id).toDomain()
        }
}
