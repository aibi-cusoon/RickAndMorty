package com.geeks.rickmorty.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.usecases.GetCharacterByIdUseCase
import com.geeks.rickmorty.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    private val getCharacterByIdUseCase: GetCharacterByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<Character>>(UiState.Loading)
    val state = _state.asStateFlow()

    fun load(id: Int) {
        viewModelScope.launch {
            _state.value = UiState.Loading

            val result = getCharacterByIdUseCase(id)

            result.fold(
                ifLeft = { failure ->
                    _state.value = UiState.Error(failure.message ?: "Ошибка загрузки")
                },
                ifRight = { character ->
                    _state.value = UiState.Success(character)
                }
            )
        }
    }
}
