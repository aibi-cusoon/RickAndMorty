package com.geeks.rickmorty.presentation.common

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

abstract class BaseFragment(layoutId: Int) : Fragment(layoutId) {
    abstract val viewModel: ViewModel


    protected fun <T> collectState(
        stateFlow: StateFlow<UiState<T>>,
        onState: (UiState<T>) -> Unit
    ) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                stateFlow.collect { onState(it) }
            }
        }
    }
}
