package com.geeks.rickmorty.presentation.detail

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.geeks.rickmorty.R
import com.geeks.rickmorty.databinding.FragmentCharacterDetailBinding
import com.geeks.rickmorty.presentation.adapter.EpisodesAdapter
import com.geeks.rickmorty.presentation.common.BaseFragment
import com.geeks.rickmorty.presentation.common.handleState
import org.koin.androidx.viewmodel.ext.android.viewModel

class CharacterDetailFragment :
    BaseFragment(R.layout.fragment_character_detail) {

    override val viewModel: CharacterDetailViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentCharacterDetailBinding.bind(view)
        val episodesAdapter = EpisodesAdapter()
        binding.rvEpisodes.adapter = episodesAdapter
        binding.rvEpisodes.layoutManager = LinearLayoutManager(requireContext())

        val id = requireArguments().getInt(ARG_ID)
        viewModel.load(id)

        collectState(viewModel.state) { state ->
            handleState(
                state = state,
                progress = binding.progress,
                onSuccess = { ui ->
                    val c = ui.character
                    binding.avatar.load(c.image)
                    binding.name.text = c.name
                    binding.status.text = "${c.status} - ${c.species}"
                    binding.gender.text = c.gender
                    binding.location.text = c.location.name
                    binding.firstSeen.text = ui.firstSeenName
                    episodesAdapter.submit(ui.episodes)
                },
                onError = {
                    Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
    companion object {
        private const val ARG_ID = "id"

        fun newInstance(id: Int) = CharacterDetailFragment().apply {
            arguments = Bundle().apply {
                putInt(ARG_ID, id)
            }
        }
    }
}
