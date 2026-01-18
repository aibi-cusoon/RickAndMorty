package com.geeks.rickmorty.domain.repository

import com.geeks.rickmorty.domain.model.Character

interface CharacterRepository {
    suspend fun getCharacters(): List<Character>
    suspend fun getCharacterById(id: Int): Character
}
