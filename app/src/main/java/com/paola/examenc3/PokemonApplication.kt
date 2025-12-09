package com.paola.examenc3

import android.app.Application
import com.paola.examenc3.data.local.PokemonDatabase
import com.paola.examenc3.data.remote.RetrofitInstance
import com.paola.examenc3.data.repository.PokemonRepository

class PokemonApplication : Application() {
    lateinit var repository: PokemonRepository

    override fun onCreate() {
        super.onCreate()
        val database = PokemonDatabase.getDatabase(this)
        repository = PokemonRepository(RetrofitInstance.api, database.pokemonDao())
    }
}