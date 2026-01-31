package com.geeks.rickmorty.presentation.characters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.geeks.rickmorty.databinding.ItemCharacterBinding
import com.geeks.rickmorty.domain.model.Character

class CharactersAdapter(
    private val onClick: (Int) -> Unit
) : PagingDataAdapter<Character, CharactersAdapter.VH>(Diff()) {

    class VH(val binding: ItemCharacterBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCharacterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position) ?: return

        holder.binding.name.text = item.name
        holder.binding.subtitle.text = "${item.status} • ${item.species}"
        holder.binding.avatar.load(item.image)
        holder.binding.location.text = item.location.name

        holder.binding.root.setOnClickListener { onClick(item.id) }
    }

    class Diff : DiffUtil.ItemCallback<Character>() {
        override fun areItemsTheSame(oldItem: Character, newItem: Character) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Character, newItem: Character) = oldItem == newItem
    }
}
