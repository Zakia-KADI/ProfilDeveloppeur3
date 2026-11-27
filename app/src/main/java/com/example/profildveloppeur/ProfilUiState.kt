package com.example.profildveloppeur

data class ProfilUiState(
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: List<Int> = emptyList(),
    val filteredProjets: List<ProjetUi> = emptyList()
)