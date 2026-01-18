package com.geeks.rickmorty.presentation.characters

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.rickmorty.R
import com.geeks.rickmorty.databinding.FragmentCharactersBinding
import com.geeks.rickmorty.presentation.common.UiState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class CharactersFragment : Fragment(R.layout.fragment_characters) {

    private val viewModel: CharactersViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("RM_TEST", "CharactersFragment opened")
        val binding = FragmentCharactersBinding.bind(view)

        val adapter = CharactersAdapter { id ->
            val bundle = Bundle().apply { putInt("id", id) }
            findNavController().navigate(R.id.action_characters_to_detail, bundle)
        }

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                when (state) {
                    UiState.Loading -> {
                        binding.progress.isVisible = true
                        binding.recycler.isVisible = false
                    }
                    is UiState.Success -> {
                        binding.progress.isVisible = false
                        binding.recycler.isVisible = true
                        adapter.submitList(state.data)
                    }
                    is UiState.Error -> {
                        binding.progress.isVisible = false
                        binding.recycler.isVisible = true
                        Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        viewModel.load()
    }
}
