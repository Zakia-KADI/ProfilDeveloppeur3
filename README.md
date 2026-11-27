# Profil développeur interactif - ProfilDeveloppeur3

## 2. Description de l'application

Cette application Android, développée en Kotlin avec Jetpack Compose,
permet de présenter mon profil, mes compétences, mes projets et mes
informations de contact.

J'ai amélioré la version précédente en ajoutant les fonctionnalités
suivantes :

- Rechercher un projet par titre, technologie ou description.
- Ajouter ou retirer un projet des favoris.
- Afficher uniquement les projets favoris.
- Afficher le nombre de projets visibles.
- Afficher ou masquer les informations de contact.

L'application dispose également d'un thème clair et d'un thème sombre.
Les données des projets sont définies localement.

## 3. États gérés par l'application

- `searchQuery` : le texte saisi dans la barre de recherche.
- `showOnlyFavorites` : indique si le filtre des favoris est activé.
- `favoriteProjectIds` : la liste des identifiants des projets favoris.
- `filteredProjets` : la liste des projets actuellement affichés.
- `showContact` : indique si les informations de contact sont visibles.

## 4. État local

### Quel état avez-vous conservé directement dans un composable et pourquoi ?

J'ai choisi de conserver l'état `showContact` directement dans le
composable `ContactSection`.

Cet état est géré avec `rememberSaveable` et `mutableStateOf`.
Il permet d'afficher ou de masquer les informations de contact.

J'ai choisi de le conserver localement car il concerne uniquement
la section contact et n'a aucun impact sur la recherche, les favoris
ou la liste des projets.

Il n'est donc pas nécessaire de le gérer dans le ViewModel.

## 5. State Hoisting

### Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?

Mon composable `ProfilScreen` est stateless pour les états principaux
car il ne stocke pas et ne modifie pas directement ces états.

Il reçoit les données à afficher en paramètres ainsi que les callbacks
permettant de transmettre les actions de l'utilisateur.

Par exemple, lorsque l'utilisateur écrit dans la barre de recherche,
`ProfilScreen` appelle le callback `onSearchQueryChange` pour transmettre
la nouvelle valeur au ViewModel.

Cette séparation permet de rendre l'écran réutilisable et indépendant
du ViewModel.

## 6. ViewModel

### Quel est le rôle de votre ViewModel dans cette application ?

Le rôle de `ProfilViewModel` est de gérer les états principaux
et la logique de l'application.

Il permet de :

- Gérer le texte de recherche.
- Ajouter ou retirer un projet des favoris.
- Activer ou désactiver le filtre des favoris.
- Calculer la liste des projets à afficher.
- Publier le nouvel état de l'écran.

Le ViewModel permet de séparer la logique de l'application de
l'affichage de l'interface.

## 7. StateFlow

### Comment l'interface est-elle informée lorsqu'un état change ?

Dans mon ViewModel, j'utilise un `MutableStateFlow` privé pour
stocker et modifier l'état de l'application.

J'utilise également un `StateFlow` public en lecture seule pour
permettre à l'interface d'observer cet état.

Le composable `ProfilContainer` observe le StateFlow grâce à
la fonction `collectAsState()`.

Lorsque l'utilisateur effectue une action, le ViewModel modifie
et publie un nouvel état.

Compose reçoit ce nouvel état et met automatiquement à jour
les parties concernées de l'interface.

Par exemple, lorsque l'utilisateur recherche le mot Kotlin,
le ViewModel filtre les projets et publie la nouvelle liste.
L'interface affiche alors les projets correspondants et actualise
le compteur.

## 8. Organisation du code

`MainActivity` Point d'entrée de l'application. Applique le thème et appelle ProfilContainer.
`ProfilViewModel` Gère les états principaux et les actions de l'utilisateur.
`ProfilUiState` Regroupe les principaux états de l'écran dans un seul objet.
`ProfilContainer` Récupère le ViewModel, observe le StateFlow et transmet les données et les callbacks à ProfilScreen.
`ProfilScreen` Affiche les données reçues sans gérer directement les états principaux.
`ProjetUi` Représente un projet avec son identifiant, son titre, ses technologies et sa description.
`sampleProjets` Fournit la liste locale des projets.
`ProjetCard` Affiche les informations d'un projet et son étoile de favori.
`ProfilHeader` Affiche le nom, le rôle et l'avatar du développeur.
`DescriptionSection` Affiche la description du profil.
`CompetencesSection` Affiche la liste des compétences.
`CompetenceCard` Affiche une compétence.
`ContactSection` Affiche les informations de contact et gère leur visibilité.
`ui.theme` Contient les couleurs, la typographie et les thèmes de l'application.

### Previews

J'ai créé deux previews représentant des états différents :

- `ProfilLightPreview` : thème clair, recherche vide, filtre
  désactivé, aucun favori et tous les projets affichés.

- `ProfilDarkPreview` : thème sombre, recherche Kotlin, filtre
  des favoris activé et deux projets favoris affichés.

Les deux previews appellent directement le composable `ProfilScreen`
sans utiliser le ViewModel.

## 9. Captures d'écran

### État initial de l'application

![État initial](captures/profil-initial.png)

### Recherche et filtre des favoris

![Recherche et favoris](captures/profil-favoris.png)

### Résumé des fonctionnalités réalisées

- **Recherche de projets :** ajout d'un champ de recherche permettant
  de filtrer les projets par titre, technologie ou description.

- **Gestion des favoris :** j'ai choisi une étoile plutôt qu'un cœur,
  car elle me semble plus adaptée à un portfolio professionnel.
  L'étoile est vide ou remplie en jaune selon l'état du favori.

- **Filtre des favoris :** utilisation d'un Switch pour afficher
  tous les projets ou uniquement les favoris.

- **Compteur de projets :** calcul du nombre de projets visibles
  directement à partir de la taille de la liste filtrée.

- **État local :** utilisation de rememberSaveable pour afficher
  ou masquer les informations de contact.

- **ViewModel :** centralisation de la gestion des états principaux
  et séparation de la logique et de l'interface.

- **UiState :** regroupement des états dans une seule classe
  ProfilUiState, avec utilisation de copy() pour les modifier.

- **StateFlow :** publication des changements d'état par le ViewModel
  et mise à jour automatique de l'interface.

- **State Hoisting :** séparation des états et de l'affichage grâce
  aux paramètres et aux callbacks.

- **Container :** connexion entre le ViewModel et le composable
  ProfilScreen.

- **Previews :** création de deux aperçus représentant des états
  différents de l'application, sans utiliser le ViewModel.
