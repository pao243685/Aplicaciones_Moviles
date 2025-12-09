package com.paola.examenc3.data.repository


import com.paola.examenc3.data.local.PokemonDao
import com.paola.examenc3.data.local.PokemonEntity
import com.paola.examenc3.data.model.PokemonDetail
import com.paola.examenc3.data.model.PokemonListResponse
import com.paola.examenc3.data.remote.PokemonApiService
import kotlinx.coroutines.flow.Flow

class PokemonRepository(
    private val api: PokemonApiService,
    private val dao: PokemonDao
) {
    suspend fun getPokemonList(offset: Int): Result<PokemonListResponse> {
        return try {
            Result.success(api.getPokemonList(offset = offset))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPokemonDetail(name: String): Result<PokemonDetail> {
        return try {
            Result.success(api.getPokemonDetail(name))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getAllFavorites(): Flow<List<PokemonEntity>> {
        return dao.getAllFavorites()
    }

    suspend fun isFavorite(id: Int): Boolean {
        return dao.getFavoriteById(id) != null
    }

    suspend fun addFavorite(pokemon: PokemonEntity) {
        dao.insertFavorite(pokemon)
    }

    suspend fun removeFavorite(pokemon: PokemonEntity) {
        dao.deleteFavorite(pokemon)
    }

    suspend fun removeFavoriteById(id: Int) {
        dao.deleteFavoriteById(id)
    }
}