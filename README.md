# Profil Développeur 3

### Fonctionnalité 1 - Recherche de projets

J'ai ajouté un champ de recherche permettant de retrouver un projet
à partir de son titre, des technologies utilisées ou de sa description.

La liste des projets se met à jour automatiquement lorsque le texte
de recherche change.

### Fonctionnalité 2 - Gestion des favoris

J'ai ajouté la possibilité d'ajouter ou de retirer un projet des favoris.

Plusieurs représentations étaient possibles, comme une étoile ou un cœur.
J'ai choisi l'étoile, car elle me semble plus adaptée à un portfolio professionnel.

L'étoile est vide lorsque le projet n'est pas favori et devient remplie
en jaune lorsqu'il est ajouté aux favoris.

### Fonctionnalité 3 - Filtre des favoris

J'ai ajouté un filtre permettant d'afficher tous les projets ou
uniquement les projets marqués comme favoris.

J'ai choisi d'utiliser un Switch pour activer ou désactiver ce filtre.

La liste se met à jour automatiquement en tenant compte de la
recherche et des favoris.

### Fonctionnalité 4 - Nombre de projets visibles

J'ai ajouté un compteur permettant d'afficher le nombre de projets
actuellement visibles.

Ce nombre se met à jour automatiquement en fonction de la recherche
et du filtre des favoris.

### Fonctionnalité 5 - Gestion d'un état local

J'ai ajouté un bouton permettant d'afficher ou de masquer
les informations de contact.

J'ai choisi de gérer cet état directement dans le composable
ContactSection(), car il concerne uniquement cette section
et n'a pas d'impact sur le reste de l'application.

### Fonctionnalité 6 - Création du ViewModel

J'ai créé un ViewModel afin de séparer la gestion de l'état
de l'affichage de l'interface.

Le ViewModel gère la recherche, les favoris, le filtre
et la liste des projets affichés.

### Fonctionnalité 7 - Création du UiState

J'ai créé une classe ProfilUiState pour regrouper les
différents états de l'écran dans un seul objet.

Cette classe contient la recherche, le filtre des favoris,
les identifiants des favoris et la liste des projets affichés.

J'utilise la fonction copy() pour modifier un état
tout en conservant les autres.

### Fonctionnalité 8 - Utilisation de StateFlow

J'ai remplacé mutableStateOf dans le ViewModel par StateFlow.

J'utilise un MutableStateFlow privé pour modifier l'état
et un StateFlow public pour permettre à l'interface de l'observer.

Grâce à collectAsState(), l'interface est informée des
changements d'état et se met à jour automatiquement.

### Fonctionnalité 9 - State Hoisting

J'ai rendu le composable ProfilScreen stateless en déplaçant
la gestion des états principaux dans le ViewModel.

ProfilScreen reçoit les données à afficher et les callbacks
permettant de transmettre les actions de l'utilisateur.

Cette séparation rend l'écran réutilisable et indépendant
du ViewModel.

L'état de visibilité du contact reste local dans ContactSection.

### Fonctionnalité 10 - Création du Container

J'ai créé un composable ProfilContainer pour faire le lien
entre le ViewModel et ProfilScreen.

Le Container récupère le ViewModel, observe le StateFlow
avec collectAsState() et transmet les données et les callbacks
à ProfilScreen.

Cette séparation permet de simplifier MainActivity
et de conserver un écran indépendant du ViewModel.
