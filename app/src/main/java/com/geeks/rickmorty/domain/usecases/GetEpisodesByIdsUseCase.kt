package com.geeks.rickmorty.domain.usecases

import com.geeks.rickmorty.data.common.Either
import com.geeks.rickmorty.data.common.Failure
import com.geeks.rickmorty.domain.repository.EpisodeRepository
import com.geeks.rickmorty.presentation.model.EpisodeUi

class GetEpisodesByIdsUseCase(
    private val repository: EpisodeRepository
) {
    suspend operator fun invoke(ids: List<Int>): Either<Failure, List<EpisodeUi>> =
        repository.getEpisodesUiByIds(ids)
}
