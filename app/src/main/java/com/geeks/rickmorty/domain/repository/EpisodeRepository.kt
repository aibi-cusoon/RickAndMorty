package com.geeks.rickmorty.domain.repository

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.presentation.model.EpisodeUi

interface EpisodeRepository {
    suspend fun getEpisodesUiByIds(ids: List<Int>): Either<Failure, List<EpisodeUi>>
}
