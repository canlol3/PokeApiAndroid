package com.example.prueba1.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.prueba1.data.model.Pokemon
@Entity("pokemon")
data class PokemonEntity(
    @PrimaryKey
    val id: Long,
    val name: String,

)
fun Pokemon.toEntity(): PokemonEntity {
    return PokemonEntity(
        id
        = this.id,
        name = this.name
    )
}
fun PokemonEntity.toModel(): Pokemon {
    return Pokemon(
        id
        = this.id,
        name = this.name,
    )
}
fun List<PokemonEntity>.toModel(): List<Pokemon> {
    return this.map(PokemonEntity::toModel)
}