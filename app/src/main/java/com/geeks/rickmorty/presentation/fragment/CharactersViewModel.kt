package com.geeks.rickmorty.presentation.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geeks.rickmorty.domain.model.Character
import com.geeks.rickmorty.domain.usecases.GetCharactersUseCase
import com.geeks.rickmorty.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Character>>>(UiState.Loading)
    val state = _state.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _state.value = UiState.Loading

            val result = getCharactersUseCase()

            result.fold(
                ifLeft = { failure ->
                    _state.value = UiState.Error(failure.message ?: "Ошибка загрузки")
                },
                ifRight = { data ->
                    _state.value = UiState.Success(data)
                }
            )
        }
    }
}
