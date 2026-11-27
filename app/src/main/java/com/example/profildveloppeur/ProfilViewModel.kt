package com.example.profildveloppeur

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfilViewModel : ViewModel() {

    private val allProjets: List<ProjetUi> = sampleProjets()

    private val _uiState = MutableStateFlow(
        ProfilUiState(
            filteredProjets = allProjets
        )
    )

    val uiState: StateFlow<ProfilUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(newValue: String) {
        updateFilteredProjets(
            _uiState.value.copy(
                searchQuery = newValue
            )
        )
    }

    fun onToggleFavoriteFilter() {
        updateFilteredProjets(
            _uiState.value.copy(
                showOnlyFavorites = !_uiState.value.showOnlyFavorites
            )
        )
    }

    fun onFavoriteClick(projectId: Int) {
        val currentState = _uiState.value

        val newFavorites =
            if (currentState.favoriteProjectIds.contains(projectId)) {
                currentState.favoriteProjectIds - projectId
            } else {
                currentState.favoriteProjectIds + projectId
            }

        updateFilteredProjets(
            currentState.copy(
                favoriteProjectIds = newFavorites
            )
        )
    }

    private fun updateFilteredProjets(state: ProfilUiState) {
        val filtered = allProjets.filter { projet ->

            val matchesSearch =
                projet.titre.contains(state.searchQuery, ignoreCase = true) ||
                        projet.technologies.contains(state.searchQuery, ignoreCase = true) ||
                        projet.description.contains(state.searchQuery, ignoreCase = true)

            val matchesFavorites =
                !state.showOnlyFavorites ||
                        state.favoriteProjectIds.contains(projet.id)

            matchesSearch && matchesFavorites
        }

        _uiState.value = state.copy(
            filteredProjets = filtered
        )
    }
}