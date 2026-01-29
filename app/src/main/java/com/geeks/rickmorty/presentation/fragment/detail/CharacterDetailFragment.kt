package com.geeks.rickmorty.presentation.detail

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.geeks.rickmorty.R
import com.geeks.rickmorty.databinding.FragmentCharacterDetailBinding
import com.geeks.rickmorty.presentation.adapter.EpisodesAdapter
import com.geeks.rickmorty.presentation.common.UiState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class CharacterDetailFragment : Fragment(R.layout.fragment_character_detail) {

    private val viewModel: CharacterDetailViewModel by viewModel()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentCharacterDetailBinding.bind(view)
        val episodesAdapter = EpisodesAdapter()
        binding.rvEpisodes.adapter = episodesAdapter
        binding.rvEpisodes.layoutManager = LinearLayoutManager(requireContext())


        val id = requireArguments().getInt(ARG_ID)
        viewModel.load(id)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                binding.progress.isVisible = state is UiState.Loading

                when (state) {
                    UiState.Loading -> Unit
                    is UiState.Success -> {
                        val ui = state.data
                        val c = ui.character
                        binding.avatar.load(c.image)
                        binding.name.text = c.name
                        binding.status.text = "${c.status} - ${c.species}"
                        binding.gender.text = c.gender
                        binding.location.text = c.location.name
                        binding.firstSeen.text = ui.firstSeenName
                        episodesAdapter.submit(ui.episodes)
                    }
                    is UiState.Error -> {
                        Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    companion object {
        private const val ARG_ID = "id"

        fun newInstance(id: Int) = CharacterDetailFragment().apply {
            arguments = Bundle().apply { putInt(ARG_ID, id) }
        }
    }
}
