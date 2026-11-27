package com.example.profildveloppeur

import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProfilContainer(
    modifier: Modifier = Modifier,
    profilViewModel: ProfilViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by profilViewModel.uiState.collectAsState()

    Log.d("TEST_CONTAINER", "Container exécuté")
    Log.d("TEST_CONTAINER", "Recherche : ${uiState.searchQuery}")

    ProfilScreen(
        nom = "Zakia Kadi",
        role = "Développeuse junior",
        description = "Étudiante en informatique, passionnée par le développement logiciel, les applications mobiles et les systèmes d'information.",
        competences = listOf(
            "Java",
            "Kotlin",
            "Python",
            "SQL",
            "HTML / CSS",
            "Git / GitHub"
        ),
        email = "z.kadi@myskolae.fr",
        projets = uiState.filteredProjets,
        searchQuery = uiState.searchQuery,
        showOnlyFavorites = uiState.showOnlyFavorites,
        favoriteProjectIds = uiState.favoriteProjectIds,
        onSearchQueryChange = {
            Log.d("TEST_CONTAINER", "Saisie : $it")
            profilViewModel.onSearchQueryChange(it)
        },
        onToggleFavoriteFilter = profilViewModel::onToggleFavoriteFilter,
        onFavoriteClick = profilViewModel::onFavoriteClick,
        onContactClick = {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:z.kadi@myskolae.fr")
            }

            try {
                context.startActivity(intent)
            } catch (e: android.content.ActivityNotFoundException) {
                Toast.makeText(
                    context,
                    "Aucune application de messagerie disponible",
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        modifier = modifier
    )
}