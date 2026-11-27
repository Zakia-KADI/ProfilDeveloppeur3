package com.example.profildveloppeur

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

class ProfilViewModel : ViewModel() {

    private val allProjets: List<ProjetUi> = sampleProjets()

    var uiState by mutableStateOf(
        ProfilUiState(
            filteredProjets = allProjets
        )
    )
        private set

    fun onSearchQueryChange(newValue: String) {
        uiState = uiState.copy(
            searchQuery = newValue
        )

        updateFilteredProjets()
    }

    fun onToggleFavoriteFilter() {
        uiState = uiState.copy(
            showOnlyFavorites = !uiState.showOnlyFavorites
        )

        updateFilteredProjets()
    }

    fun onFavoriteClick(projectId: Int) {
        val newFavorites =
            if (uiState.favoriteProjectIds.contains(projectId)) {
                uiState.favoriteProjectIds - projectId
            } else {
                uiState.favoriteProjectIds + projectId
            }

        uiState = uiState.copy(
            favoriteProjectIds = newFavorites
        )

        updateFilteredProjets()
    }

    private fun updateFilteredProjets() {
        val filtered = allProjets.filter { projet ->

            val matchesSearch =
                projet.titre.contains(uiState.searchQuery, ignoreCase = true) ||
                        projet.technologies.contains(uiState.searchQuery, ignoreCase = true) ||
                        projet.description.contains(uiState.searchQuery, ignoreCase = true)

            val matchesFavorites =
                !uiState.showOnlyFavorites ||
                        uiState.favoriteProjectIds.contains(projet.id)

            matchesSearch && matchesFavorites
        }

        uiState = uiState.copy(
            filteredProjets = filtered
        )
    }
}