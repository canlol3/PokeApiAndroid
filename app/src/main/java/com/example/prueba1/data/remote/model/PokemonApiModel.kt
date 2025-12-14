package com.example.prueba1.data.remote.model


import com.google.gson.annotations.SerializedName

data class PokemonListRemote(
    val results: List<PokemonListItemRemote>
)
data class PokemonListItemRemote(
    val name: String,
    val url: String
)
data class PokemonRemote(
    val id: Long,
    val name: String,
    val campo1: String,
    val campo2: String
)