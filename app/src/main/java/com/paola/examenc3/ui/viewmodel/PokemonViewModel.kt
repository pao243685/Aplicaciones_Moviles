package com.paola.examenc3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paola.examenc3.data.local.PokemonEntity
import com.paola.examenc3.data.model.PokemonBasic
import com.paola.examenc3.data.model.PokemonDetail
import com.paola.examenc3.data.repository.PokemonRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PokemonUiState(
    val pokemonList: List<PokemonBasic> = emptyList(),
    val filteredList: List<PokemonBasic> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val canLoadMore: Boolean = true
)

class PokemonViewModel(private val repository: PokemonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(PokemonUiState())
    val uiState: StateFlow<PokemonUiState> = _uiState.asStateFlow()

    private val _selectedPokemon = MutableStateFlow<PokemonDetail?>(null)
    val selectedPokemon: StateFlow<PokemonDetail?> = _selectedPokemon.asStateFlow()

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    val favorites: StateFlow<List<PokemonEntity>> = repository.getAllFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private var currentOffset = 0
    private var isLoadingMore = false

    init {
        loadPokemonList()
    }

    fun loadPokemonList() {
        if (isLoadingMore) return

        viewModelScope.launch {
            isLoadingMore = true
            _uiState.update { it.copy(isLoading = true) }

            repository.getPokemonList(currentOffset).fold(
                onSuccess = { response ->
                    val newList = _uiState.value.pokemonList + response.results
                    currentOffset += 20
                    _uiState.update {
                        it.copy(
                            pokemonList = newList,
                            filteredList = if (it.searchQuery.isEmpty()) newList else filterList(newList, it.searchQuery),
                            isLoading = false,
                            error = null
                        )
                    }
                },
                onFailure = { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Error desconocido"
                        )
                    }
                }
            )
            isLoadingMore = false
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update {
            it.copy(
                searchQuery = query,
                filteredList = filterList(it.pokemonList, query)
            )
        }
    }

    private fun filterList(list: List<PokemonBasic>, query: String): List<PokemonBasic> {
        if (query.isEmpty()) return list
        return list.filter { it.name.contains(query, ignoreCase = true) }
    }

    fun loadPokemonDetail(name: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            repository.getPokemonDetail(name).fold(
                onSuccess = { detail ->
                    _selectedPokemon.value = detail
                    checkIfFavorite(detail.id)
                    _uiState.update { it.copy(isLoading = false, error = null) }
                },
                onFailure = { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Error al cargar detalles"
                        )
                    }
                }
            )
        }
    }

    private fun checkIfFavorite(id: Int) {
        viewModelScope.launch {
            _isFavorite.value = repository.isFavorite(id)
        }
    }

    fun toggleFavorite() {
        val pokemon = _selectedPokemon.value ?: return

        viewModelScope.launch {
            if (_isFavorite.value) {
                repository.removeFavoriteById(pokemon.id)
                _isFavorite.value = false
            } else {
                val entity = PokemonEntity(
                    id = pokemon.id,
                    name = pokemon.name,
                    imageUrl = pokemon.sprites.other?.official_artwork?.front_default
                        ?: pokemon.sprites.front_default ?: "",
                    types = pokemon.types.joinToString(", ") { it.type.name },
                    height = pokemon.height,
                    weight = pokemon.weight
                )
                repository.addFavorite(entity)
                _isFavorite.value = true
            }
        }
    }

    fun removeFavorite(pokemon: PokemonEntity) {
        viewModelScope.launch {
            repository.removeFavorite(pokemon)
        }
    }
}