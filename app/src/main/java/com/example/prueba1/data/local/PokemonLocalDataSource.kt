package com.example.prueba1.data.local
import com.example.prueba1.data.PokemonDataSource
import com.example.prueba1.data.model.Pokemon
import com.example.prueba1.di.ApplicationScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
class PokemonLocalDataSource @Inject constructor(
    @ApplicationScope private val scope: CoroutineScope,
    private val dao: PokemonDao
): PokemonDataSource {
    override suspend fun addAll(lista: List<Pokemon>) {
        withContext(Dispatchers.IO) {
            lista.forEach { objeto ->
                val entity = objeto.toEntity()
                dao.insert(entity)
            }
        }
    }
    override fun observe(): Flow<Result<List<Pokemon>>> {
        return dao.observeAll().map { entities ->
            Result.success(entities.toModel())
        }
    }
    override suspend fun readAll(): Result<List<Pokemon>> {
        return withContext(Dispatchers.IO) {
            Result.success(dao.getAll().toModel())
        }
    }
    override suspend fun readOne(id: Long): Result<Pokemon> {
        return withContext(Dispatchers.IO) {
            val entity = dao.readById(id)
            if (entity == null) {
                Result.failure(PokemonNotFoundException())
            } else {
                Result.success(entity.toModel())
            }
        }
    }
    override suspend fun isError() {
        TODO("Not yet implemented")
    }
}