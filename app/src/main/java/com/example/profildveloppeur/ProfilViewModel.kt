package com.example.profildveloppeur

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

class ProfilViewModel : ViewModel() {

    private val allProjets: List<ProjetUi> = sampleProjets()

    var searchQuery by mutableStateOf("")
        private set

    var showOnlyFavorites by mutableStateOf(false)
        private set

    var favoriteProjectIds by mutableStateOf(listOf<Int>())
        private set

    val filteredProjets: List<ProjetUi>
        get() = allProjets.filter { projet ->

            val matchesSearch =
                projet.titre.contains(searchQuery, ignoreCase = true) ||
                        projet.technologies.contains(searchQuery, ignoreCase = true) ||
                        projet.description.contains(searchQuery, ignoreCase = true)

            val matchesFavorites =
                !showOnlyFavorites ||
                        favoriteProjectIds.contains(projet.id)

            matchesSearch && matchesFavorites
        }

    fun onSearchQueryChange(newValue: String) {
        searchQuery = newValue
    }

    fun onToggleFavoriteFilter() {
        showOnlyFavorites = !showOnlyFavorites
    }

    fun onFavoriteClick(projectId: Int) {
        favoriteProjectIds =
            if (favoriteProjectIds.contains(projectId)) {
                favoriteProjectIds - projectId
            } else {
                favoriteProjectIds + projectId
            }
    }
}